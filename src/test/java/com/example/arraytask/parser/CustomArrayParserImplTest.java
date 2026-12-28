package com.example.arraytask.parser;

import com.example.arraytask.exception.ArrayTaskException;
import com.example.arraytask.parser.impl.CustomArrayParserImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CustomArrayParserImplTest {

    private static final String VALID_LINE = "11 - 2 - 42";
    private static final int[] EXPECTED_ARRAY = {11, 2, 42};
    private static final String INVALID_LINE = "1, 2, x3";

    private final CustomArrayParser parser = new CustomArrayParserImpl();

    @Test
    void parseLineShouldReturnIntArrayForValidLine() throws ArrayTaskException {
        // given
        String input = VALID_LINE;

        // when
        int[] actual = parser.parseLine(input);

        // then
        assertArrayEquals(EXPECTED_ARRAY, actual);
    }

    @Test
    void parseLineShouldThrowExceptionForInvalidLine() {
        // given
        String input = INVALID_LINE;

        // when & then
        assertThrows(ArrayTaskException.class, () -> parser.parseLine(input));
    }
}
