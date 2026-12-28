package com.example.arraytask.service.impl;

import com.example.arraytask.entity.CustomIntArray;
import com.example.arraytask.exception.ArrayTaskException;
import com.example.arraytask.service.ArrayCalculationService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.OptionalDouble;
import java.util.OptionalInt;

public class ArrayCalculationServiceImpl implements ArrayCalculationService {

  private static final Logger LOGGER = LogManager.getLogger(ArrayCalculationServiceImpl.class);

  @Override
  public OptionalInt findMin(CustomIntArray customArray) throws ArrayTaskException {
    validateNotNull(customArray);
    int[] elements = customArray.getArray();
    if (elements.length > 0) {
      int min = elements[0];
      for (int i = 1; i < elements.length; i++) {
        if (elements[i] < min) {
          min = elements[i];
        }
      }
      LOGGER.info("Found min value: {}", min);
      return OptionalInt.of(min);
    }
    LOGGER.warn("Array is empty, cannot find min value");
    return OptionalInt.empty();
  }

  @Override
  public OptionalInt findMax(CustomIntArray customArray) throws ArrayTaskException {
    validateNotNull(customArray);
    int[] elements = customArray.getArray();
    if (elements.length > 0) {
      int max = elements[0];
      for (int i = 1; i < elements.length; i++) {
        if (elements[i] > max) {
          max = elements[i];
        }
      }
      LOGGER.info("Found max value: {}", max);
      return OptionalInt.of(max);
    }
    LOGGER.warn("Array is empty, cannot find max value");
    return OptionalInt.empty();
  }

  @Override
  public OptionalInt calculateSum(CustomIntArray customArray) throws ArrayTaskException {
    validateNotNull(customArray);
    int[] elements = customArray.getArray();
    if (elements.length > 0) {
      int sum = 0;
      for (int element : elements) {
        sum += element;
      }
      LOGGER.info("Calculated sum: {}", sum);
      return OptionalInt.of(sum);
    }
    LOGGER.warn("Array is empty, cannot calculate sum");
    return OptionalInt.empty();
  }

  @Override
  public OptionalDouble calculateAverage(CustomIntArray customArray) throws ArrayTaskException {
    validateNotNull(customArray);
    int[] elements = customArray.getArray();
    if (elements.length > 0) {
      double sum = 0;
      for (int element : elements) {
        sum += element;
      }
      double average = sum / elements.length;
      LOGGER.info("Calculated average: {}", average);
      return OptionalDouble.of(average);
    }
    LOGGER.warn("Array is empty, cannot calculate average");
    return OptionalDouble.empty();
  }

  private void validateNotNull(CustomIntArray customArray) throws ArrayTaskException {
    if (customArray == null) {
      LOGGER.error("CustomIntArray object is null");
      throw new ArrayTaskException("CustomIntArray cannot be null");
    }
  }
}
