package com.jpage4500.hubitat.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;

public class NetworkHelper {
    private static final Logger log = LoggerFactory.getLogger(NetworkHelper.class);

    private static final int CONNECT_TIMEOUT_MS = 5000;
    /** the hub compiles the code before it answers an upload: a big app on a busy hub takes a while */
    private static final int READ_TIMEOUT_MS = 30000;

    // Simple cookie store for all requests (not domain/path specific)
    private final Map<String, String> cookieStore = new java.util.HashMap<>();

    /** accept any HTTPS certificate: a hub's certificate is self-signed */
    private final boolean trustAllCertificates;

    public static class HttpResponse {
        public int status;                          // -1 for error
        public String body;                         // response body or error message
        /** Location header of a redirect (eg: to the hub's login page), or null */
        public String location;
    }

    public NetworkHelper() {
        this(false);
    }

    public NetworkHelper(boolean trustAllCertificates) {
        this.trustAllCertificates = trustAllCertificates;
    }

    public boolean hasCookie(String name) {
        return cookieStore.containsKey(name);
    }

    private HttpURLConnection open(String urlStr, String method) throws Exception {
        URL url = URI.create(urlStr).toURL();
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        if (trustAllCertificates && conn instanceof HttpsURLConnection https) {
            https.setSSLSocketFactory(trustAllSocketFactory());
            https.setHostnameVerifier((hostname, session) -> true);
        }
        conn.setRequestMethod(method);
        conn.setConnectTimeout(CONNECT_TIMEOUT_MS);
        conn.setReadTimeout(READ_TIMEOUT_MS);
        conn.setInstanceFollowRedirects(false);
        return conn;
    }

    private static SSLSocketFactory trustAllSocketFactory;

    private static synchronized SSLSocketFactory trustAllSocketFactory() throws Exception {
        if (trustAllSocketFactory == null) {
            TrustManager trustAll = new X509TrustManager() {
                @Override
                public void checkClientTrusted(X509Certificate[] chain, String authType) {
                }

                @Override
                public void checkServerTrusted(X509Certificate[] chain, String authType) {
                }

                @Override
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            };
            SSLContext context = SSLContext.getInstance("TLS");
            context.init(null, new TrustManager[]{trustAll}, null);
            trustAllSocketFactory = context.getSocketFactory();
        }
        return trustAllSocketFactory;
    }

    public HttpResponse getRequest(String urlStr) {
        // TODO: come up with some default headers
        return getRequest(urlStr, null);
    }

    public HttpResponse getRequest(String urlStr, Map<String, String> headers) {
        HttpResponse response = new HttpResponse();
        try {
            HttpURLConnection conn = open(urlStr, "GET");

            addHeaders(conn, headers);
            addCookies(conn);

            response.status = conn.getResponseCode();
            response.location = conn.getHeaderField("Location");
            log.debug("getRequest: {}, http:{}", urlStr, response.status);
            storeCookies(conn.getHeaderFields());
            // http:302 has no body
            if (conn.getContentLength() == 0) {
                log.debug("getRequest: no body");
                return response;
            }

            InputStream inputStream = getInputStream(conn);
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
                response.body = sb.toString();
            }
            log.debug("getRequest: GOT: {}", response.body.length());
        } catch (Exception e) {
            log.error("getRequest: error connecting to hub: {}, {}", urlStr, e.getMessage());
            response.status = -1;
            response.body = e.getMessage();
        }
        return response;
    }

    private InputStream getInputStream(HttpURLConnection conn) throws IOException {
        int responseCode = conn.getResponseCode();
        InputStream inputStream = (responseCode >= 200 && responseCode < 300) ? conn.getInputStream() : conn.getErrorStream();
        String encoding = conn.getContentEncoding();
        if ("gzip".equalsIgnoreCase(encoding)) {
            inputStream = new GZIPInputStream(inputStream);
        } else if ("deflate".equalsIgnoreCase(encoding)) {
            inputStream = new InflaterInputStream(inputStream);
        }
        return inputStream;
    }

    public HttpResponse postRequest(String urlStr, String body) {
        // TODO: come up with some default headers
        return postRequest(urlStr, body, null);
    }

    public HttpResponse postRequest(String urlStr, String body, Map<String, String> headers) {
        HttpResponse response = new HttpResponse();
        try {
            HttpURLConnection conn = open(urlStr, "POST");
            conn.setDoOutput(true);

            addHeaders(conn, headers);
            addCookies(conn);

            // Send body
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = body.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            response.status = conn.getResponseCode();
            response.location = conn.getHeaderField("Location");
            log.debug("postRequest: {}, http:{}, bodyLen:{}", urlStr, response.status, body.length());
            storeCookies(conn.getHeaderFields());
            // http:302 has no body
            if (conn.getContentLength() == 0) return response;

            InputStream inputStream = getInputStream(conn);
            try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = br.readLine()) != null) {
                    sb.append(line.trim());
                }
                response.body = sb.toString();
            }
            // only log body if error
            if (response.status != 200) {
                log.error("postRequest: http:{}: {}", response.status, response.body);
            } else {
                log.debug("postRequest: OK: {}", response.body);
            }
        } catch (Exception e) {
            log.error("postRequest: error connecting to hub: {}, {}", urlStr, e.getMessage());
            response.status = -1;
            response.body = e.getMessage();
        }
        return response;
    }

    private void addHeaders(HttpURLConnection conn, Map<String, String> headers) {
        // Set request headers if provided
        boolean hasReferer = false;
        if (headers != null) {
            log.debug("addHeaders: {}", GsonHelper.toJson(headers));
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                String key = entry.getKey();
                if ("Referer".equalsIgnoreCase(key)) {
                    hasReferer = true;
                }
                String value = entry.getValue();
                conn.setRequestProperty(key, value);
            }
        }
        if (!hasReferer) {
            // always add referer header
            conn.setRequestProperty("Referer", conn.getURL().toString());
            //log.trace("addHeaders: Referer: {}", conn.getURL().toString());
        }
    }

    private void addCookies(HttpURLConnection conn) {
        // Add cookies if present
        String cookieHeader = getCookieHeader();
        if (cookieHeader != null) {
            log.debug("addCookies: cookie: " + cookieHeader);
            conn.setRequestProperty("Cookie", cookieHeader);
        }
    }

    private void storeCookies(Map<String, List<String>> headers) {
        if (headers == null) return;
        List<String> setCookies = headers.get("Set-Cookie");
        if (setCookies != null) {
            for (String cookie : setCookies) {
                int eq = cookie.indexOf('=');
                int semi = cookie.indexOf(';');
                if (eq > 0) {
                    String name = cookie.substring(0, eq).trim();
                    String value = semi > eq ? cookie.substring(eq + 1, semi) : cookie.substring(eq + 1);
                    log.debug("storeCookies: name: {}, value: {}", name, value);
                    cookieStore.put(name, value);
                }
            }
        }
    }

    private String getCookieHeader() {
        if (cookieStore.isEmpty()) return null;
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : cookieStore.entrySet()) {
            if (!sb.isEmpty()) sb.append("; ");
            sb.append(entry.getKey()).append("=").append(entry.getValue());
        }
        return sb.toString();
    }

    /**
     * Ensure url starts with http/https and does not end with /
     */
    public String formatUrl(String url) {
        if (!TextUtils.startsWith(url, "http")) {
            url = "https://" + url;
        }
        if (TextUtils.endsWith(url, "/")) {
            url = url.substring(0, url.length() - 1);
        }
        return url;
    }
}
