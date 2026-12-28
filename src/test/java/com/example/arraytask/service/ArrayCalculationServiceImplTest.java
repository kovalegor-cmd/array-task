package com.example.arraytask.service;

import com.example.arraytask.entity.CustomIntArray;
import com.example.arraytask.exception.ArrayTaskException;
import com.example.arraytask.service.impl.ArrayCalculationServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.OptionalDouble;
import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArrayCalculationServiceImplTest {

    private static final int[] SAMPLE_NUMBERS = {10, -5, 25, 0};
    private static final int EXPECTED_MIN = -5;
    private static final int EXPECTED_MAX = 25;
    private static final int EXPECTED_SUM = 30;
    private static final double EXPECTED_AVERAGE = 7.5;

    private final ArrayCalculationService service = new ArrayCalculationServiceImpl();

    @Test
    void findMinShouldReturnExpectedMinimumValue() throws ArrayTaskException {
        // given
        CustomIntArray array = new CustomIntArray(SAMPLE_NUMBERS);

        // when
        OptionalInt actual = service.findMin(array);

        // then
        assertEquals(OptionalInt.of(EXPECTED_MIN), actual);
    }

    @Test
    void findMaxShouldReturnExpectedMaximumValue() throws ArrayTaskException {
        // given
        CustomIntArray array = new CustomIntArray(SAMPLE_NUMBERS);

        // when
        OptionalInt actual = service.findMax(array);

        // then
        assertEquals(OptionalInt.of(EXPECTED_MAX), actual);
    }

    @Test
    void calculateSumShouldReturnExpectedSum() throws ArrayTaskException {
        // given
        CustomIntArray array = new CustomIntArray(SAMPLE_NUMBERS);

        // when
        OptionalInt actual = service.calculateSum(array);

        // then
        assertEquals(OptionalInt.of(EXPECTED_SUM), actual);
    }

    @Test
    void calculateAverageShouldReturnExpectedAverage() throws ArrayTaskException {
        // given
        CustomIntArray array = new CustomIntArray(SAMPLE_NUMBERS);

        // when
        OptionalDouble actual = service.calculateAverage(array);

        // then
        assertEquals(OptionalDouble.of(EXPECTED_AVERAGE), actual);
    }

    @Test
    void findMinShouldThrowExceptionWhenArrayIsNull() {
        // given
        CustomIntArray nullArray = null;

        // when & then
        assertThrows(ArrayTaskException.class, () -> service.findMin(nullArray));
    }
}
