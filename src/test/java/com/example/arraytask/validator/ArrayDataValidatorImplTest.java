package com.example.arraytask.validator;

import com.example.arraytask.validator.impl.ArrayDataValidatorImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayDataValidatorImplTest {

    private static final String VALID_SEMICOLON_LINE = "1; 2; 3";
    private static final String VALID_DASH_LINE = "11 - 2 - 42";
    private static final String INVALID_CHARS_LINE = "1, 2, x3, 6..5, 77";
    private static final String EMPTY_LINE = "   ";

    private final ArrayDataValidator validator = new ArrayDataValidatorImpl();

    @Test
    void isValidLineShouldReturnTrueForValidSemicolonSeparatedLine() {
        // given
        String input = VALID_SEMICOLON_LINE;

        // when
        boolean actual = validator.isValidLine(input);

        // then
        assertTrue(actual);
    }

    @Test
    void isValidLineShouldReturnTrueForValidDashSeparatedLine() {
        // given
        String input = VALID_DASH_LINE;

        // when
        boolean actual = validator.isValidLine(input);

        // then
        assertTrue(actual);
    }

    @Test
    void isValidLineShouldReturnFalseForLineWithLetters() {
        // given
        String input = INVALID_CHARS_LINE;

        // when
        boolean actual = validator.isValidLine(input);

        // then
        assertFalse(actual);
    }

    @Test
    void isValidLineShouldReturnFalseForBlankLine() {
        // given
        String input = EMPTY_LINE;

        // when
        boolean actual = validator.isValidLine(input);

        // then
        assertFalse(actual);
    }
}
