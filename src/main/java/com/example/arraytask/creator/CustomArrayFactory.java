package com.example.arraytask.creator;

import com.example.arraytask.entity.CustomIntArray;
import com.example.arraytask.exception.ArrayTaskException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CustomArrayFactory {

  private static final Logger LOGGER = LogManager.getLogger(CustomArrayFactory.class);

  public CustomIntArray createArray(int[] elements) throws ArrayTaskException {
    if (elements == null) {
      LOGGER.error("Attempted to create CustomIntArray from null array");
      throw new ArrayTaskException("Source array cannot be null");
    }
    LOGGER.info("Creating CustomIntArray with length: {}", elements.length);
    return new CustomIntArray(elements);
  }
}
