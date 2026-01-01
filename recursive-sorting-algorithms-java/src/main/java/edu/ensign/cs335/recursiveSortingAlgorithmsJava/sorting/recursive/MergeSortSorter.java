package edu.ensign.cs335.recursiveSortingAlgorithmsJava.sorting.recursive;

/**
 * Name:
 * CS 335
 * This is the class where you are implement the Merge Sort algorithm.  You are free to add private methods.
 *  Your task is to implement the Merge Sort algorithm so all unit tests pass.
 */
public class MergeSortSorter implements RecursiveSorter {

    /**
     * TODO Implement this method and any other private methods needed for the Merge Sort.
     * @param unsortedArray The array of Strings to be sorted.
     * @param sortOrder The order of the sort (either ASCENDING or DESCENDING)
     * @return The array of String sorted appropriately.
     */

    @Override
    public String[] sort(final String[] unsortedArray, SortOrder sortOrder) {
       
       // These lines of codes ensure that the unsortedArray and sortOrder are not null and the array is not empty. 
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

        /*
      * The following code snippet is the implementation of the Quick Sort algorithm. 
      * With the help of the following youtube video:https://www.youtube.com/watch?v=bOk35XmHPKs&t=1142s
      */

        // The following lines of code first, create a variable to store the mid point of the unsortedArray, then create two other arrays to store the left and right halves of the unsortedArray. 
    int midArray = unsortedArray.length / 2;
    String[] leftArray = new String[midArray];
    String[] rightArray = new String[unsortedArray.length - midArray];
    
    // The following lines of code populate the left and right arrays with the left and right halves of the unsortedArray.
    for (int i = 0; i < midArray; i++) {
        leftArray[i] = unsortedArray[i];
    }

    for ( int i = midArray; i < unsortedArray.length; i++) {
          rightArray[i - midArray] = unsortedArray[i];
    }

    // The following lines of code recursively sort the left and right arrays.
    sort(leftArray, sortOrder);
    sort(rightArray, sortOrder);

    // The following line of code merges the left and right arrays sorted arrays.
    merge(unsortedArray, leftArray, rightArray, sortOrder);
    //

        return unsortedArray;
    }

    // The merge method merges the left and right arrays into the unsortedArray.

    private static void merge(String[] unsortedArray, String[] leftArray, String[] rightArray, SortOrder sortOrder ) {
        
        int i = 0; // iterator for the leftArray
        int j = 0; // iterator for the rightArray
        int k = 0;  // iterator for the mergedArray
    

        // This while loop will loop through the left and right arrays as long as the iterators are less than the length of the left and right arrays respectively.
        
        while(i < leftArray.length && j < rightArray.length) {

            // if the sortOrder is ASCENDING and the leftArray element is less than the rightArray element or the sortOrder is DESCENDING and the leftArray element is greater than the rightArray element, 
            // the leftArray element is added to the unsortedArray and the iterator for the leftArray is incremented.
            // We increment the iterator for the leftArray to move to the next element in the leftArray. this ensures that the leftArray element is not added to the unsortedArray again.

            // 
            if( (sortOrder == SortOrder.ASCENDING && leftArray[i].compareTo(rightArray[j]) < 0) || 
                (sortOrder == SortOrder.DESCENDING && leftArray[i].compareTo(rightArray[j]) > 0)) {
                unsortedArray[k] = leftArray[i];
                i++;
            } else {
                // if it isn't the case that the leftArray element is less than the rightArray element, 
                // the rightArray element is added to the unsortedArray and the iterator for the rightArray is incremented.
                unsortedArray[k] = rightArray[j];
                j++;
            }
            // The iterator for the unsortedArray is incremented to move to the next element in the unsortedArray.
            k++;
        }

        // The following while loops add the remaining elements in the left and right arrays to the unsortedArray.
        while ( i < leftArray.length) {
            unsortedArray[k] = leftArray[i];
            i++;
            k++;
        }

        while ( j < rightArray.length) {
            unsortedArray[k] = rightArray[j];
            j++;
            k++;
        }
    }
}