package com.jpage4500.hubitat.utils;

/**
 * Groovy source helpers for keyword searches that must skip comments (and optionally string contents)
 */
public final class GroovyText {
    private GroovyText() {
    }

    /**
     * @param blankStrings true = also blank string contents ("abc" -> "   "); the quotes themselves are kept
     * @return source with comments (and string contents) replaced by spaces
     * NOTE: same length as text, newlines kept - an index found in the result is valid in the original text
     * NOTE: best effort - slashy strings (/regex/) and GString ${..} nesting aren't parsed; good enough for keyword
     * searches
     */
    public static String blankComments(String text, boolean blankStrings) {
        if (TextUtils.isEmpty(text)) return "";
        StringBuilder sb = new StringBuilder(text);
        int len = text.length();
        int i = 0;
        while (i < len) {
            char c = text.charAt(i);
            if (text.startsWith("//", i)) {
                int end = text.indexOf('\n', i);
                if (end < 0) end = len;
                blank(sb, i, end);
                i = end;
            } else if (text.startsWith("/*", i)) {
                int end = text.indexOf("*/", i + 2);
                end = end < 0 ? len : end + 2;
                blank(sb, i, end);
                i = end;
            } else if (text.startsWith("\"\"\"", i) || text.startsWith("'''", i)) {
                String quote = text.substring(i, i + 3);
                int end = indexOfUnescaped(text, quote, i + 3, false);
                if (end < 0) end = len;
                if (blankStrings) blank(sb, i + 3, end);
                i = Math.min(len, end + 3);
            } else if (c == '"' || c == '\'') {
                // single-line strings: stop at the end of the line so one stray quote can't swallow the file
                int end = indexOfUnescaped(text, String.valueOf(c), i + 1, true);
                if (end < 0) end = len;
                if (blankStrings) blank(sb, i + 1, end);
                // a string cut off by a newline: resume at the newline itself
                i = end < len && text.charAt(end) == c ? end + 1 : end;
            } else {
                i++;
            }
        }
        return sb.toString();
    }

    /** spaces over [start, end), keeping newlines so line structure survives */
    private static void blank(StringBuilder sb, int start, int end) {
        for (int i = start; i < end; i++) {
            if (sb.charAt(i) != '\n') sb.setCharAt(i, ' ');
        }
    }

    /**
     * @param stopAtNewline true = give up at the end of the line (returns the newline's index)
     * @return index of the next unescaped quote (or newline), or -1
     */
    private static int indexOfUnescaped(String text, String quote, int from, boolean stopAtNewline) {
        for (int i = from; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '\\') {
                i++;
            } else if (stopAtNewline && c == '\n') {
                return i;
            } else if (text.startsWith(quote, i)) {
                return i;
            }
        }
        return -1;
    }
}
