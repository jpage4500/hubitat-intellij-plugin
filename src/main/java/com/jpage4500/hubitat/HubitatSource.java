package com.jpage4500.hubitat;

import com.jpage4500.hubitat.utils.GroovyText;
import com.jpage4500.hubitat.utils.TextUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Reads values out of a Hubitat app/driver source file: the definition(..) block and "key: value" comments.
 * <p>
 * Pure text functions (no IntelliJ classes) so they can be unit tested - see HubitatSourceTest.
 */
public final class HubitatSource {
    private static final Logger log = LoggerFactory.getLogger(HubitatSource.class);

    /** longest value parseValue() will accept (name, namespace, ip, id, ..) */
    private static final int MAX_VALUE_LENGTH = 256;

    /** matches "definition(" and "definition (" - the app/driver header block */
    private static final Pattern DEFINITION_PATTERN = Pattern.compile("\\bdefinition\\s*\\(");

    /** cache of key -> pattern used by parseValue() */
    private static final Map<String, Pattern> keyPatternMap = new ConcurrentHashMap<>();

    private HubitatSource() {
    }

    /**
     * Find the contents of the definition(..) block - both apps and drivers have one:
     * <p>
     * metadata { definition(name: "x", namespace: "y") { .. } }   <- driver
     * definition(name: "x", namespace: "y")                       <- app
     *
     * NOTE: comments are ignored - both a commented-out definition(..) above the real one and a commented-out
     * "// name: .." line inside it
     *
     * @return text *between* the parenthesis (comments blanked out) or null if not found
     */
    public static String parseDefinition(String text) {
        if (TextUtils.isEmpty(text)) return null;
        // both are the same length as text, so indexes line up:
        // - code: no comments or string contents - where "definition(" and "name:" are real code
        // - source: no comments, strings intact - what parseValue() reads the values from
        String code = GroovyText.blankComments(text, true);
        String source = GroovyText.blankComments(text, false);
        Matcher matcher = DEFINITION_PATTERN.matcher(code);
        while (matcher.find()) {
            // matcher ends on the '(' itself
            int openIndex = matcher.end() - 1;
            int closeIndex = findClosingParen(code, openIndex);
            if (closeIndex < 0) continue;
            // skip any definition(..) that doesn't declare a name (eg. a helper method named definition)
            if (keyPattern("name").matcher(code.substring(openIndex + 1, closeIndex)).find()) {
                return source.substring(openIndex + 1, closeIndex);
            }
        }
        log.debug("parseDefinition: not found");
        return null;
    }

    /**
     * @param code source with comments and string contents blanked (GroovyText.blankComments) - so every paren
     *             left is real code and quotes don't need tracking
     * @return index of the ')' matching the '(' at openIndex or -1
     */
    private static int findClosingParen(String code, int openIndex) {
        int depth = 0;
        for (int i = openIndex; i < code.length(); i++) {
            char c = code.charAt(i);
            if (c == '(') {
                depth++;
            } else if (c == ')') {
                depth--;
                if (depth == 0) return i;
            }
        }
        return -1;
    }

    /**
     * Look up a value the user added in a comment (hub, type, id):
     * <p>
     * // hubitat start
     * // hub: 192.168.0.200
     * // type: device
     * // id: 1782
     * // hubitat end
     * <p>
     * NOTE: only comments are searched so we never pick up a value from code (eg. "[id: 5]")
     */
    public static String parseComment(String text, String key) {
        if (TextUtils.isEmpty(text)) return null;

        // prefer the "hubitat start/end" block when it exists
        int startIndex = TextUtils.indexOf(text, "hubitat start");
        if (startIndex >= 0) {
            int endIndex = text.indexOf("hubitat end", startIndex);
            if (endIndex < 0) endIndex = text.length();
            return parseValue(text.substring(startIndex, endIndex), key);
        }

        for (String line : text.split("\n")) {
            String trimmed = line.trim();
            if (!TextUtils.startsWithAny(trimmed, false, "//", "*", "/*")) continue;
            String value = parseValue(trimmed, key);
            if (value != null) return value;
        }
        log.debug("parseComment: key not found: {}", key);
        return null;
    }

    /**
     * Find "key: value" within the given text; handles quoted and unquoted values
     * <p>
     * name: "File Manager Device",   ->  File Manager Device
     * name: 'go2rtc',                ->  go2rtc
     * // id: 1782                    ->  1782
     *
     * @param text scope to search - NOT the entire file (see parseDefinition/parseComment)
     */
    public static String parseValue(String text, String key) {
        if (TextUtils.isEmpty(text)) return null;
        Matcher matcher = keyPattern(key).matcher(text);
        while (matcher.find()) {
            String value = matcher.group(1);
            if (value == null) continue;
            value = value.trim();
            // remove surrounding quotes
            if (value.length() >= 2 && (value.charAt(0) == '\"' || value.charAt(0) == '\'')) {
                value = value.substring(1, value.length() - 1).trim();
            } else if (value.endsWith("*/")) {
                // unquoted value in a one-line block comment: /* id: 1782 */
                value = value.substring(0, value.length() - 2).trim();
            }
            if (TextUtils.isEmpty(value)) continue;
            if (value.length() > MAX_VALUE_LENGTH) {
                log.error("parseValue: {} exceeded max length: {}", key, value.length());
                return null;
            }
            log.debug("parseValue: {} = \"{}\"", key, value);
            return value;
        }
        log.debug("parseValue: key not found: {}", key);
        return null;
    }

    /**
     * matches: <key>: "value" | 'value' | value
     * NOTE: the lookbehind stops "name" from matching "fileName:" or "displayName:"
     */
    private static Pattern keyPattern(String key) {
        return keyPatternMap.computeIfAbsent(key, k -> Pattern.compile(
                "(?<![A-Za-z0-9_])" + Pattern.quote(k) + "\\s*:[ \\t]*(\"[^\"]*\"|'[^']*'|[^,)\\r\\n]*)"));
    }
}
