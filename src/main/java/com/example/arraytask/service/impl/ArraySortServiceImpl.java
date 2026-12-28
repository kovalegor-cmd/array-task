package com.example.arraytask.service.impl;

import com.example.arraytask.entity.CustomIntArray;
import com.example.arraytask.exception.ArrayTaskException;
import com.example.arraytask.service.ArraySortService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ArraySortServiceImpl implements ArraySortService {

  private static final Logger LOGGER = LogManager.getLogger(ArraySortServiceImpl.class);

  @Override
  public void bubbleSort(CustomIntArray customArray) throws ArrayTaskException {
    if (customArray == null) {
      LOGGER.error("CustomIntArray is null for bubbleSort");
      throw new ArrayTaskException("CustomIntArray cannot be null");
    }
    int[] elements = customArray.getArray();
    int length = elements.length;
    for (int i = 0; i < length - 1; i++) {
      for (int j = 0; j < length - i - 1; j++) {
        if (elements[j] > elements[j + 1]) {
          int temp = elements[j];
          elements[j] = elements[j + 1];
          elements[j + 1] = temp;
        }
      }
    }
    customArray.setArray(elements);
    LOGGER.info("Completed bubble sort on array of length {}", length);
  }

  @Override
  public void insertionSort(CustomIntArray customArray) throws ArrayTaskException {
    if (customArray == null) {
      LOGGER.error("CustomIntArray is null for insertionSort");
      throw new ArrayTaskException("CustomIntArray cannot be null");
    }
    int[] elements = customArray.getArray();
    int length = elements.length;
    for (int i = 1; i < length; i++) {
      int key = elements[i];
      int j = i - 1;
      while (j >= 0 && elements[j] > key) {
        elements[j + 1] = elements[j];
        j--;
      }
      elements[j + 1] = key;
    }
    customArray.setArray(elements);
    LOGGER.info("Completed insertion sort on array of length {}", length);
  }
}
