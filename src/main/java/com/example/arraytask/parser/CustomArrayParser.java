package com.example.arraytask.parser;

import com.example.arraytask.exception.ArrayTaskException;

public interface CustomArrayParser {
  int[] parseLine(String line) throws ArrayTaskException;
}
