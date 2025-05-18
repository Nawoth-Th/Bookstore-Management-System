package com.bookstore.algorithm;

import java.util.Comparator;

/**
* Implementation of the QuickSort algorithm.
* Used to sort books by price or rating.
*/
public class QuickSort {
   
   /**
    * Sorts an array using the QuickSort algorithm.
    * @param array The array to sort
    * @param comparator The comparator to determine the order
    * @param <T> The type of elements in the array
    */
   public static <T> void sort(T[] array, Comparator<T> comparator) {
       if (array == null || array.length <= 1) {
           return;
       }
    
       // Check if already sorted as an optimization
       if (isSorted(array, comparator)) {
           return;
       }
    
       quickSort(array, 0, array.length - 1, comparator);
   }

    /**
     * Checks if an array is already sorted according to the given comparator.
     * This can be used as an optimization before sorting.
     *
     * @param array The array to check
     * @param comparator The comparator to determine the order
     * @param <T> The type of elements in the array
     * @return true if the array is sorted, false otherwise
     */
    public static <T> boolean isSorted(T[] array, Comparator<T> comparator) {
        if (array == null || array.length <= 1) {
            return true;
        }

        for (int i = 0; i < array.length - 1; i++) {
            if (comparator.compare(array[i], array[i + 1]) > 0) {
                return false;
            }
        }

        return true;
    }
   
   /**
    * Recursive QuickSort implementation.
    */
   private static <T> void quickSort(T[] array, int low, int high, Comparator<T> comparator) {
       if (low < high) {
           // Partition the array and get the pivot index
           int pivotIndex = partition(array, low, high, comparator);
           
           // Recursively sort the sub-arrays
           quickSort(array, low, pivotIndex - 1, comparator);
           quickSort(array, pivotIndex + 1, high, comparator);
       }
   }
   
   /**
    * Partitions the array and returns the pivot index.
    */
   private static <T> int partition(T[] array, int low, int high, Comparator<T> comparator) {
       // Choose the rightmost element as the pivot
       T pivot = array[high];
       
       // Index of the smaller element
       int i = low - 1;
       
       for (int j = low; j < high; j++) {
           // If the current element is less than or equal to the pivot
           if (comparator.compare(array[j], pivot) <= 0) {
               i++;
               
               // Swap array[i] and array[j]
               T temp = array[i];
               array[i] = array[j];
               array[j] = temp;
           }
       }
       
       // Swap array[i+1] and array[high] (the pivot)
       T temp = array[i + 1];
       array[i + 1] = array[high];
       array[high] = temp;
       
       // Return the pivot index
       return i + 1;
   }
}
