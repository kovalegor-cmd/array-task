package com.example.arraytask.main;

import com.example.arraytask.creator.CustomArrayFactory;
import com.example.arraytask.entity.CustomIntArray;
import com.example.arraytask.exception.ArrayTaskException;
import com.example.arraytask.parser.CustomArrayParser;
import com.example.arraytask.parser.impl.CustomArrayParserImpl;
import com.example.arraytask.reader.CustomFileReader;
import com.example.arraytask.reader.impl.CustomFileReaderImpl;
import com.example.arraytask.service.ArrayCalculationService;
import com.example.arraytask.service.ArraySortService;
import com.example.arraytask.service.impl.ArrayCalculationServiceImpl;
import com.example.arraytask.service.impl.ArraySortServiceImpl;
import com.example.arraytask.validator.ArrayDataValidator;
import com.example.arraytask.validator.impl.ArrayDataValidatorImpl;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class Main {

  private static final Logger LOGGER = LogManager.getLogger(Main.class);
  private static final String DATA_FILE_PATH = "data/arrays.txt";

  public static void main(String[] args) {
    CustomFileReader fileReader = new CustomFileReaderImpl();
    ArrayDataValidator validator = new ArrayDataValidatorImpl();
    CustomArrayParser parser = new CustomArrayParserImpl();
    CustomArrayFactory factory = new CustomArrayFactory();
    ArrayCalculationService calculationService = new ArrayCalculationServiceImpl();
    ArraySortService sortService = new ArraySortServiceImpl();

    try {
      List<String> lines = fileReader.readLines(DATA_FILE_PATH);
      for (String line : lines) {
        boolean isValid = validator.isValidLine(line);
        if (isValid) {
          int[] rawNumbers = parser.parseLine(line);
          CustomIntArray array = factory.createArray(rawNumbers);
          LOGGER.info("Created entity: {}", array);

          OptionalInt min = calculationService.findMin(array);
          OptionalInt max = calculationService.findMax(array);
          OptionalInt sum = calculationService.calculateSum(array);
          OptionalDouble average = calculationService.calculateAverage(array);

          LOGGER.info("Calculations -> min: {}, max: {}, sum: {}, average: {}",
                  min, max, sum, average);

          CustomIntArray bubbleSorted = factory.createArray(rawNumbers);
          sortService.bubbleSort(bubbleSorted);
          LOGGER.info("Bubble sorted: {}", bubbleSorted);

          CustomIntArray insertionSorted = factory.createArray(rawNumbers);
          sortService.insertionSort(insertionSorted);
          LOGGER.info("Insertion sorted: {}", insertionSorted);
        } else {
          LOGGER.warn("Skipped invalid line: '{}'", line);
        }
      }
    } catch (ArrayTaskException e) {
      LOGGER.error("Application execution failed", e);
    }
  }
}
