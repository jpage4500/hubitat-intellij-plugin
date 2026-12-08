package com.jpage4500.hubitat.utils;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GroovyTextTest {

    @Test
    void lineComment() {
        assertEquals("a = 1           \nb", GroovyText.blankComments("a = 1 // comment\nb", false));
    }

    @Test
    void blockCommentKeepsNewlines() {
        assertEquals("a    \n    b", GroovyText.blankComments("a /* \n */ b", false));
    }

    @Test
    void unclosedBlockComment() {
        assertEquals("a      ", GroovyText.blankComments("a /* x ", false));
    }

    @Test
    void commentMarkersInsideStringsAreKept() {
        String text = "def u = \"http://x/*y*/\"";
        assertEquals(text, GroovyText.blankComments(text, false));
        assertEquals("def u = \"" + " ".repeat("http://x/*y*/".length()) + "\"", GroovyText.blankComments(text, true));
    }

    @Test
    void stringContents() {
        assertEquals("x = \"   \" + '   '", GroovyText.blankComments("x = \"abc\" + 'def'", true));
        assertEquals("x = \"abc\" + 'def'", GroovyText.blankComments("x = \"abc\" + 'def'", false));
    }

    @Test
    void escapedQuotes() {
        assertEquals("s = \"      \" + x", GroovyText.blankComments("s = \"a\\\"b//\" + x", true));
    }

    @Test
    void tripleQuotedStrings() {
        assertEquals("s = \"\"\"  \n  \"\"\" + x", GroovyText.blankComments("s = \"\"\"a\"\n'b\"\"\" + x", true));
        assertEquals("s = '''   '''    ", GroovyText.blankComments("s = '''a\"b''' // ", true));
    }

    @Test
    void unterminatedStringStopsAtEndOfLine() {
        // one stray quote must not swallow the rest of the file
        assertEquals("s = \"    \nb = 1     ", GroovyText.blankComments("s = \"oops\nb = 1 // c", true));
    }

    @Test
    void emptyInput() {
        assertEquals("", GroovyText.blankComments("", true));
        assertEquals("", GroovyText.blankComments(null, true));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "def x = 1 // c\n/* block\n comment */ def y = \"a//b\" + '''c\n\"d''' + 'e\\'f'\n",
            "s = \"unterminated\nnext line",
            "/* unterminated",
            "'''unterminated triple",
            "x = \"ends with escape\\",
    })
    void sameLengthAndLines(String text) {
        for (boolean blankStrings : new boolean[]{true, false}) {
            String result = GroovyText.blankComments(text, blankStrings);
            assertEquals(text.length(), result.length());
            for (int i = 0; i < text.length(); i++) {
                assertEquals(text.charAt(i) == '\n', result.charAt(i) == '\n', "newline at " + i);
            }
        }
    }
}
