/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

/**
 *
 * @author sjmak
 */

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayList<T> implements ArrayListInterface<T> {
  private T[] array;
  private int numberOfEntries;
  private static final int DEFAULT_CAPACITY = 5;

  public ArrayList() {
    this(DEFAULT_CAPACITY);
  }

  public ArrayList(int initialCapacity) {
    numberOfEntries = 0;
    array = (T[]) new Object[initialCapacity];
  }

  @Override
  public boolean add(T newEntry) {
      if(isFull()){
          doubleArray();
      }
    array[numberOfEntries] = newEntry;
    numberOfEntries++;
    return true;
  }

    @Override
    public boolean add(int newPosition, T newEntry) {
        boolean isSuccessful = true;

        if ((newPosition >= 1) && (newPosition <= numberOfEntries + 1)) {
            if (isFull()) {
                doubleArray();  // Ensure array has enough space
            }
            makeRoom(newPosition);
            array[newPosition - 1] = newEntry;
            numberOfEntries++;
        } else {
            isSuccessful = false;
        }

        return isSuccessful;
    }

    @Override
    public T remove(int givenPosition) {
      T result = null;

      if ((givenPosition >= 1) && (givenPosition <= numberOfEntries)) {
        result = array[givenPosition - 1];

        if (givenPosition < numberOfEntries) {
          removeGap(givenPosition);
        }

        numberOfEntries--;
      }

      return result;
    }

  @Override
  public void clear() {
    numberOfEntries = 0;
  }

  @Override
  public boolean replace(int givenPosition, T newEntry) {
    boolean isSuccessful = true;

    if ((givenPosition >= 1) && (givenPosition <= numberOfEntries)) {
      array[givenPosition - 1] = newEntry;
    } else {
      isSuccessful = false;
    }

    return isSuccessful;
  }

  @Override
  public T getEntry(int givenPosition) {
    T result = null;

    if ((givenPosition >= 1) && (givenPosition <= numberOfEntries)) {
      result = array[givenPosition - 1];
    }

    return result;
  }

    @Override
    public boolean contains(T anEntry) {
        for (int i = 0; i < numberOfEntries; i++) {
            if (array[i].equals(anEntry)) {
                return true;
            }
        }
        return false;
    }


  @Override
  public int getNumberOfEntries() {
    return numberOfEntries;
  }

  @Override
  public boolean isEmpty() {
    return numberOfEntries == 0;
  }

  @Override
  public boolean isFull() {
    return numberOfEntries == array.length;
  }
  
  public void doubleArray(){
      T[] oldArray = array;
      int oldSize = oldArray.length;
      array = (T[]) new Object[oldSize * 2];
      System.arraycopy(oldArray, 0, array, 0, oldSize);
  }

  @Override
  public String toString() {
    String outputStr = "";
    for (int index = 0; index < numberOfEntries; ++index) {
      outputStr += array[index] + "\n";
    }

    return outputStr;
  }

  
  private void makeRoom(int newPosition) {
    int newIndex = newPosition - 1;
    int lastIndex = numberOfEntries - 1;

    // move each entry to next higher index, starting at end of
    // array and continuing until the entry at newIndex is moved
    for (int index = lastIndex; index >= newIndex; index--) {
      array[index + 1] = array[index];
    }
  }


  private void removeGap(int givenPosition) {
    // move each entry to next lower position starting at entry after the
    // one removed and continuing until end of array
    int removedIndex = givenPosition - 1;
    int lastIndex = numberOfEntries - 1;

    for (int index = removedIndex; index < lastIndex; index++) {
      array[index] = array[index + 1];
    }
  }
  
    @Override
    public Iterator<T> getIterator(){
        return new ArrayListIterator();
    }
  
    private class ArrayListIterator implements Iterator<T>{
        private int nextIndex;
        private boolean canRemove = false;  // Flag to track if remove() is valid
      
        public ArrayListIterator(){
          nextIndex = 0;
        }
      
        @Override
        public boolean hasNext(){
          return nextIndex < numberOfEntries;
        }
      
        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements.");
            }
            canRemove = true;  // Allow remove after calling next
            return array[nextIndex++];
        }
        
        @Override
        public void remove() {
            if (!canRemove) {
                throw new IllegalStateException("Remove operation not allowed.");
            }
            // Remove the current element and adjust the array
            ArrayList.this.remove(nextIndex - 1);
            nextIndex--;  // Adjust index after removal
            canRemove = false;  // Prevent consecutive remove calls
        }
    }
  
  // Method to reverse the ArrayList
    public void reverse() {
        int left = 0;
        int right = numberOfEntries - 1;
        while (left < right) {
            T temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }

 
}
