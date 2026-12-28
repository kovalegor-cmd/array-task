package com.example.arraytask.reader.impl;

import com.example.arraytask.exception.ArrayTaskException;
import com.example.arraytask.reader.CustomFileReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class CustomFileReaderImpl implements CustomFileReader {

  private static final Logger LOGGER = LogManager.getLogger(CustomFileReaderImpl.class);

  @Override
  public List<String> readLines(String filePath) throws ArrayTaskException {
    if (filePath == null || filePath.isBlank()) {
      LOGGER.error("File path is null or empty");
      throw new ArrayTaskException("File path cannot be null or empty");
    }
    Path path = Paths.get(filePath);
    try {
      List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
      LOGGER.info("Read {} lines from file: {}", lines.size(), filePath);
      return lines;
    } catch (IOException e) {
      LOGGER.error("Error reading file at path: {}", filePath, e);
      throw new ArrayTaskException("Failed to read file: " + filePath, e);
    }
  }
}
