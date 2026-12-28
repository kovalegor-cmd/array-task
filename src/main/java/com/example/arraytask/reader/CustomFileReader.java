package com.example.arraytask.reader;

import com.example.arraytask.exception.ArrayTaskException;
import java.util.List;

public interface CustomFileReader {
  List<String> readLines(String filePath) throws ArrayTaskException;
}
