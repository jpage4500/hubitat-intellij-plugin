package com.jpage4500.hubitat;

import com.jpage4500.hubitat.utils.GroovyText;
import com.jpage4500.hubitat.utils.TextUtils;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Finds the preferences a Hubitat app/driver declares with input(..). Hubitat makes each one a variable named after
 * the input: after {@code input name: "debugLog", type: "bool"} the code can use {@code if (debugLog)}.
 * <p>
 * Handles named and positional forms, with or without parens, across lines:
 * <pre>
 * input name: "debugLog", type: "bool", title: "Debug logging"
 * input "switches", "capability.switch", multiple: true
 * input(name: "level", type: "number",
 *       range: "1..100")
 * </pre>
 * Names built at runtime ({@code "sw${i}"}, a variable) are skipped. Pure text, no IntelliJ classes.
 */
public final class HubitatInputs {
    /** "input" as a call: not "def input = ..", "input.size()", "myinput", "settings.input" */
    private static final Pattern INPUT_PATTERN = Pattern.compile("(?<![A-Za-z0-9_$.])input(?=\\s*[(\"'A-Za-z_])");

    /** a named argument: "name: .." */
    private static final Pattern KEY_PATTERN = Pattern.compile("^\\s*([A-Za-z_][A-Za-z0-9_]*)\\s*:");

    private static final Pattern IDENTIFIER_PATTERN = Pattern.compile("[A-Za-z_][A-Za-z0-9_]*");

    /** input types that are display-only: no value, no variable */
    private static final List<String> NO_VALUE_TYPES = List.of("paragraph", "button", "href", "label");

    private HubitatInputs() {
    }

    /**
     * @param name       variable name
     * @param type       Hubitat input type ("bool", "capability.switch") or null if not given
     * @param multiple   multiple: true (a list)
     * @param nameOffset index in the file of the name's first character (inside the quotes)
     */
    public record Input(String name, String type, boolean multiple, int nameOffset) {
        /** Java type of the variable, for completion: "java.lang.Boolean", "java.util.List<..DeviceWrapper>" */
        public String javaType() {
            String t = type == null ? "" : type.toLowerCase();
            if (t.startsWith("capability.") || t.startsWith("device.")) {
                return multiple ? "java.util.List<com.hubitat.app.DeviceWrapper>" : "com.hubitat.app.DeviceWrapper";
            }
            return switch (t) {
                case "bool", "boolean" -> "java.lang.Boolean";
                case "number" -> "java.lang.Number";
                case "decimal" -> "java.math.BigDecimal";
                case "enum", "mode" -> multiple ? "java.util.List<java.lang.String>" : "java.lang.String";
                case "text", "string", "textarea", "password", "email", "phone", "time", "date", "color", "icon" ->
                        "java.lang.String";
                default -> "java.lang.Object";
            };
        }
    }

    /**
     * every input(..) with a literal name, first one wins when a name is declared twice (eg: on 2 pages)
     */
    public static List<Input> parse(String text) {
        if (TextUtils.isEmpty(text)) return List.of();
        // same length as text, so indexes line up:
        // - code: no comments or string contents - where the real input calls, parens and commas are
        // - source: no comments, strings intact - what values are read from
        String code = GroovyText.blankComments(text, true);
        String source = GroovyText.blankComments(text, false);
        Map<String, Input> result = new LinkedHashMap<>();
        Matcher matcher = INPUT_PATTERN.matcher(code);
        while (matcher.find()) {
            Input input = parseCall(code, source, matcher.end());
            if (input != null) result.putIfAbsent(input.name(), input);
        }
        return new ArrayList<>(result.values());
    }

    /** @param start index just after "input" */
    private static Input parseCall(String code, String source, int start) {
        int i = skipSpaces(code, start);
        if (i >= code.length()) return null;
        int argsStart, argsEnd;
        if (code.charAt(i) == '(') {
            argsStart = i + 1;
            argsEnd = findClose(code, i);
            if (argsEnd < 0) return null;
        } else {
            argsStart = i;
            argsEnd = findStatementEnd(code, i);
        }

        String name = null, type = null;
        int nameOffset = -1;
        boolean multiple = false;
        int positional = 0;
        for (int[] arg : splitArgs(code, argsStart, argsEnd)) {
            Matcher key = KEY_PATTERN.matcher(code.substring(arg[0], arg[1]));
            if (key.find()) {
                int valueStart = arg[0] + key.end();
                switch (key.group(1)) {
                    case "name" -> {
                        int[] literal = stringLiteral(code, valueStart, arg[1]);
                        if (literal == null) return null;   // name from a variable: can't know it
                        name = source.substring(literal[0], literal[1]);
                        nameOffset = literal[0];
                    }
                    case "type" -> {
                        int[] literal = stringLiteral(code, valueStart, arg[1]);
                        if (literal != null) type = source.substring(literal[0], literal[1]);
                    }
                    case "multiple" -> multiple = source.substring(valueStart, arg[1]).trim().equals("true");
                    default -> {
                    }
                }
            } else {
                // positional: input "name", "type"
                int[] literal = stringLiteral(code, arg[0], arg[1]);
                if (positional == 0) {
                    if (literal == null) return null;
                    name = source.substring(literal[0], literal[1]);
                    nameOffset = literal[0];
                } else if (positional == 1 && literal != null) {
                    type = source.substring(literal[0], literal[1]);
                }
                positional++;
            }
        }
        // a GString name ("sw${i}") isn't an identifier, so it's skipped here too
        if (name == null || !IDENTIFIER_PATTERN.matcher(name).matches()) return null;
        if (type != null && NO_VALUE_TYPES.contains(type.toLowerCase())) return null;
        return new Input(name, type, multiple, nameOffset);
    }

    /**
     * a whole argument that is just a quoted string: "abc" or 'abc'
     *
     * @return {start, end} of the contents (inside the quotes), or null
     */
    private static int[] stringLiteral(String code, int from, int to) {
        int i = skipSpaces(code, from);
        if (i >= to) return null;
        char quote = code.charAt(i);
        if (quote != '"' && quote != '\'') return null;
        // string contents are blanked in code, so the next quote is the closing one
        int end = code.indexOf(quote, i + 1);
        if (end < 0 || end >= to) return null;
        // nothing else in the argument ("a" + b isn't a literal)
        if (skipSpaces(code, end + 1) < to) return null;
        return new int[]{i + 1, end};
    }

    /** {start, end} of each top-level argument */
    private static List<int[]> splitArgs(String code, int start, int end) {
        List<int[]> args = new ArrayList<>();
        int depth = 0, argStart = start;
        for (int i = start; i < end; i++) {
            char c = code.charAt(i);
            if (c == '(' || c == '[' || c == '{') depth++;
            else if (c == ')' || c == ']' || c == '}') depth--;
            else if (c == ',' && depth == 0) {
                args.add(new int[]{argStart, i});
                argStart = i + 1;
            }
        }
        if (code.substring(argStart, end).trim().length() > 0) args.add(new int[]{argStart, end});
        return args;
    }

    /** index of the bracket closing the one at open, or -1 */
    private static int findClose(String code, int open) {
        int depth = 0;
        for (int i = open; i < code.length(); i++) {
            char c = code.charAt(i);
            if (c == '(' || c == '[' || c == '{') depth++;
            else if (c == ')' || c == ']' || c == '}') {
                if (--depth == 0) return i;
            }
        }
        return -1;
    }

    /**
     * end of a paren-less call: a newline (unless the line ends with a comma, ie: more arguments follow), ';', or
     * the '}' closing the enclosing block
     */
    private static int findStatementEnd(String code, int start) {
        int depth = 0;
        char last = 0;
        for (int i = start; i < code.length(); i++) {
            char c = code.charAt(i);
            if (c == '(' || c == '[' || c == '{') depth++;
            else if (c == ')' || c == ']' || c == '}') {
                if (--depth < 0) return i;
            } else if (depth == 0 && (c == ';' || (c == '\n' && last != ','))) {
                return i;
            }
            if (!Character.isWhitespace(c)) last = c;
        }
        return code.length();
    }

    private static int skipSpaces(String code, int i) {
        while (i < code.length() && Character.isWhitespace(code.charAt(i))) i++;
        return i;
    }
}
