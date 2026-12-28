package com.example.arraytask.service;

import com.example.arraytask.entity.CustomIntArray;
import com.example.arraytask.exception.ArrayTaskException;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public interface ArrayCalculationService {
  OptionalInt findMin(CustomIntArray customArray) throws ArrayTaskException;
  OptionalInt findMax(CustomIntArray customArray) throws ArrayTaskException;
  OptionalInt calculateSum(CustomIntArray customArray) throws ArrayTaskException;
  OptionalDouble calculateAverage(CustomIntArray customArray) throws ArrayTaskException;
}
