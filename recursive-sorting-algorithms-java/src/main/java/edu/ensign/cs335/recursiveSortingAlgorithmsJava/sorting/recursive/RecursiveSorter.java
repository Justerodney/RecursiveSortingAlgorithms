package edu.ensign.cs335.recursiveSortingAlgorithmsJava.sorting.recursive;

/**
 * Class: CS335
 * The interface that defines sorting order and declares the entry method for the sorting activity.
 *
 * DO NOT CHANGE THIS INTERFACE.
 */
public interface RecursiveSorter {

    /**
     *
     */
    enum SortOrder{
        ASCENDING,
        DESCENDING
    }

    /**
     * Entry method to be implemented in each concrete class.
     * @param unsortedArray The array of Strings to be sorted.
     * @param sortOrder The order of the sort (either ASCENDING or DESCENDING)
     * @return The array of String sorted appropriately.
     */
    String[] sort(final String[] unsortedArray, SortOrder sortOrder);
}