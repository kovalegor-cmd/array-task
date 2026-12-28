package com.example.arraytask.parser.impl;

import com.example.arraytask.exception.ArrayTaskException;
import com.example.arraytask.parser.CustomArrayParser;
import com.example.arraytask.validator.ArrayDataValidator;
import com.example.arraytask.validator.impl.ArrayDataValidatorImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CustomArrayParserImpl implements CustomArrayParser {

  private static final Logger LOGGER = LogManager.getLogger(CustomArrayParserImpl.class);
  private static final String DELIMITER_REGEX = "\\s*([,;]|\\s+-\\s+|\\s+)\\s*";
  private final ArrayDataValidator validator = new ArrayDataValidatorImpl();

  @Override
  public int[] parseLine(String line) throws ArrayTaskException {
    boolean isValid = validator.isValidLine(line);
    if (isValid) {
      String trimmedLine = line.trim();
      String[] parts = trimmedLine.split(DELIMITER_REGEX);
      int[] result = new int[parts.length];
      for (int i = 0; i < parts.length; i++) {
        result[i] = Integer.parseInt(parts[i]);
      }
      LOGGER.info("Successfully parsed line into array of size {}", result.length);
      return result;
    }
    LOGGER.error("Invalid line format for parsing: {}", line);
    throw new ArrayTaskException("Invalid array data line: " + line);
  }
}
