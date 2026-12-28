package com.example.arraytask.service;

import com.example.arraytask.entity.CustomIntArray;
import com.example.arraytask.exception.ArrayTaskException;
import com.example.arraytask.service.impl.ArraySortServiceImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArraySortServiceImplTest {

    private static final int[] UNSORTED_DATA = {42, -3, 15, 0, 8};
    private static final int[] SORTED_DATA = {-3, 0, 8, 15, 42};

    private final ArraySortService sortService = new ArraySortServiceImpl();

    @Test
    void bubbleSortShouldSortArrayInAscendingOrder() throws ArrayTaskException {
        // given
        CustomIntArray actualArray = new CustomIntArray(UNSORTED_DATA);
        CustomIntArray expectedArray = new CustomIntArray(SORTED_DATA);

        // when
        sortService.bubbleSort(actualArray);

        // then
        assertEquals(expectedArray, actualArray);
    }

    @Test
    void insertionSortShouldSortArrayInAscendingOrder() throws ArrayTaskException {
        // given
        CustomIntArray actualArray = new CustomIntArray(UNSORTED_DATA);
        CustomIntArray expectedArray = new CustomIntArray(SORTED_DATA);

        // when
        sortService.insertionSort(actualArray);

        // then
        assertEquals(expectedArray, actualArray);
    }
}
