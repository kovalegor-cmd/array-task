package com.example.arraytask.service;

import com.example.arraytask.entity.CustomIntArray;
import com.example.arraytask.exception.ArrayTaskException;

public interface ArraySortService {
  void bubbleSort(CustomIntArray customArray) throws ArrayTaskException;
  void insertionSort(CustomIntArray customArray) throws ArrayTaskException;
}
