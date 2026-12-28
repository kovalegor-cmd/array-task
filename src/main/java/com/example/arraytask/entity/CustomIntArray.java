package com.example.arraytask.entity;

import java.util.Arrays;

public class CustomIntArray {

  private int[] array;

  public CustomIntArray(int[] array) {
    if (array != null) {
      this.array = Arrays.copyOf(array, array.length);
    } else {
      this.array = new int[0];
    }
  }

  public int[] getArray() {
    return Arrays.copyOf(array, array.length);
  }

  public void setArray(int[] array) {
    if (array != null) {
      this.array = Arrays.copyOf(array, array.length);
    } else {
      this.array = new int[0];
    }
  }

  public int getLength() {
    return array.length;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) {
      return true;
    }
    if (obj == null || getClass() != obj.getClass()) {
      return false;
    }
    CustomIntArray other = (CustomIntArray) obj;
    if (this.array.length != other.array.length) {
      return false;
    }
    for (int i = 0; i < this.array.length; i++) {
      if (this.array[i] != other.array[i]) {
        return false;
      }
    }
    return true;
  }

  @Override
  public int hashCode() {
    int result = 1;
    for (int element : array) {
      result = 31 * result + element;
    }
    return result;
  }

  @Override
  public String toString() {
    StringBuilder builder = new StringBuilder("CustomIntArray{array=");
    builder.append(Arrays.toString(array));
    builder.append('}');
    return builder.toString();
  }
}
