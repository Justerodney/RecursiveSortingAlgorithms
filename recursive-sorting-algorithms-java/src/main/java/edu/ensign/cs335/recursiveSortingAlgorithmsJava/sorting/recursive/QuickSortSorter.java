package edu.ensign.cs335.recursiveSortingAlgorithmsJava.sorting.recursive;

/**
 * Name:Juste Bouithy
 * Class: CS 335
 * This is the class where you are to implement the Quick Sort algorithm. You are free to add private methods.
 *  Your task is to implement the Quick Sort algorithm so all unit tests pass.
 */
public class QuickSortSorter<Grade> implements RecursiveSorter {

    /**
     * TODO Implement this method and any other private methods needed for the Quick Sort.
     * @param unsortedArray The array of Strings to be sorted.
     * @param sortOrder The order of the sort (either ASCENDING or DESCENDING)
     * @return
     */

     /*
      * The following code snippet is the implementation of the Quick Sort algorithm. 
      * With the help of the following youtube video:https://www.youtube.com/watch?v=h8eyY7dIiN4
      */
    @Override
    public String[] sort(final String[] unsortedArray, SortOrder sortOrder) {
       

        // These lines of codes will help ensuring that the unsortedArray and sortOrder are not null and the array is not empty.
        if (unsortedArray == null) {
            throw new IllegalArgumentException("The array cannot be null.");
       } 
       if (sortOrder == null) {
              throw new IllegalArgumentException("The sortOrder cannot be null.");
       }
       if ( unsortedArray.length == 0) {
            throw new IllegalArgumentException("The array cannot be empty.");    
       }

        if (unsortedArray.length < 2) {
            return unsortedArray;
        }

        // The following line of code is the entry point for the recursive quick sort algorithm.
        // It will sort the unsortedArray in the order specified by sortOrder. 
        // 0 here specifies the lowest index of the array and unsortedArray.length - 1 specifies the highest index of the array.

        quickSort(unsortedArray, 0, unsortedArray.length - 1, sortOrder);


        // At this point the unsortedArray is sorted and the following line of code returns the sorted array.
        return unsortedArray;
    }

    private void quickSort(String[] unsortedArray, int i, int j, SortOrder sortOrder) {
        // This the base case for the recursive call.
        // i and j here represent the lowest and highest index of the array or sub-array.
       if ( i >= j) {
        return;
       }

       // The pivot will help us partition the array into two halves.
       String pivot = unsortedArray[j];

       // The leftPointer and rightPointer will help us traverse the array from left to right and right to left respectively.
        int leftPointer = i;
        int rightPointer = j - 1;


        // As long as the leftPointer is less than or equal to the rightPointer, we will continue to traverse the array.
        while(leftPointer <= rightPointer) {
             if ( sortOrder == SortOrder.ASCENDING) {

                // This lines of code finds the first element from the left that is greater than the pivot.
                // Then the leftPointer is incremented.
                while (unsortedArray[leftPointer].compareTo(pivot) < 0 && leftPointer <= rightPointer) {
                    leftPointer++;
                } 
                // This lines of code finds the first element from the right that is less than the pivot.
                // Then the rightPointer is decremented.
                while (unsortedArray[rightPointer].compareTo(pivot) > 0 && leftPointer <= rightPointer) {
                    rightPointer--;
                }
             } else {
                // If it isn't in ascending order, then it is in descending order.
                while (unsortedArray[leftPointer].compareTo(pivot) > 0 && leftPointer <= rightPointer ) {
                    leftPointer++;
                }
                while (unsortedArray[rightPointer].compareTo(pivot) < 0 && leftPointer <= rightPointer) {
                    rightPointer--;
                }
             }

             // If the leftPointer is less than or equal to the rightPointer, we swap the elements at the leftPointer and rightPointer.
             if ( leftPointer <= rightPointer) {
                    swap(unsortedArray, leftPointer, rightPointer);

                    // We need to increment the leftPointer and decrement the rightPointer to continue traversing the array.
                    leftPointer++;
                    rightPointer--;
             }
             
        }
        
        // At this point, the leftPointer is greater than the rightPointer and we swap the element at the leftPointer with the pivot.
        swap(unsortedArray, leftPointer, j); // j here is the index of the pivot.
        pivot = unsortedArray[leftPointer];  // The pivot is now the element at the leftPointer.


        // We call quickSort twice because we need to sort the left and right halves of the array. 
        // i here represents the lowest index of the array and leftPointer - 1 represents the highest index of the left half of the array.
        quickSort(unsortedArray, i, leftPointer - 1, sortOrder); // It is leftPointer - 1 because we don't want to include the pivot in the left half of the array.
        quickSort(unsortedArray, leftPointer + 1, j, sortOrder); // It is leftPointer + 1 because we don't want to include the pivot in the right half of the array.

    }

    // This method swaps the elements at index1 and index2 in the unsortedArray.

    private static void swap(String[] unsortedArray, int index1, int index2) {
        String temp = unsortedArray[index1];
        unsortedArray[index1] = unsortedArray[index2];
        unsortedArray[index2] = temp;
    }
}