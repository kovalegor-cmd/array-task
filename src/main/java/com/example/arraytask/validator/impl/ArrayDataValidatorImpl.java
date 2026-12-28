package com.example.arraytask.validator.impl;

import com.example.arraytask.validator.ArrayDataValidator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ArrayDataValidatorImpl implements ArrayDataValidator {

  private static final Logger LOGGER = LogManager.getLogger(ArrayDataValidatorImpl.class);
  private static final String VALID_ARRAY_LINE_REGEX = "^\\s*-?\\d+(\\s*([,;]|\\s+-\\s+|\\s+)\\s*-?\\d+)*\\s*$";

  @Override
  public boolean isValidLine(String line) {
    if (line != null && !line.isBlank()) {
      boolean matches = line.matches(VALID_ARRAY_LINE_REGEX);
      LOGGER.debug("Validation result for line '{}': {}", line, matches);
      return matches;
    }
    LOGGER.debug("Line is null or blank");
    return false;
  }
}
