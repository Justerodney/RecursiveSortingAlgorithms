package edu.ensign.cs335.recursiveSortingAlgorithmsJava.sorting.recursive;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Class: CS335
 * Unit tests for the MergeSortSorter.
 *
 * PLEASE DO NOT MODIFY THESE TESTS.
 */
public class MergeSortSorterTest extends Assertions {

    private final RecursiveSorter sorter = new MergeSortSorter();

    private static final String KENNY = "Kenny";
    private static final String MEGAN = "Megan";
    private static final String CHANNING = "Channing";
    private static final String STUART = "Stuart";
    private static final String MATT = "Matt";
    private static final String JOY = "Joy";
    private static final String MELISSA = "Melissa";
    private static final String DAVID = "David";
    private static final String DAVE = "Dave";
    private static final String MATTHEW = "Matthew";
    private static final String KEVIN = "Kevin";
    private static final String LINCOLN = "Lincoln";
    private static final String CASEY = "Casey";
    private static final String KRISTINA = "Kristina";
    private static final String SARA = "Sara";
    private static final String[] unsortedStrings = {KENNY, MEGAN, CHANNING, STUART, MATT, JOY, MELISSA, DAVID,
            DAVE, MATTHEW, KEVIN, LINCOLN, CASEY, KRISTINA, SARA};

    @Test
    public void testSortWithNullSortOrderArg() {

        assertThrows(IllegalArgumentException.class, () -> sorter.sort(unsortedStrings, null));
    }

    @Test
    public void testSortWithEmptyArrayArg() {
        String[] strings = new String[0];

        assertThrows(IllegalArgumentException.class, () -> sorter.sort(strings, RecursiveSorter.SortOrder.DESCENDING));
    }

    @Test
    public void testSortWithNullArrayArg() {
        assertThrows(IllegalArgumentException.class, () -> sorter.sort(null, RecursiveSorter.SortOrder.ASCENDING));
    }

    @Test
    public void testSortAscending() {
        String[] sortedStrings = this.sorter.sort(unsortedStrings, RecursiveSorter.SortOrder.ASCENDING);

        assertEquals(CASEY, sortedStrings[0]);
        assertEquals(CHANNING, sortedStrings[1]);
        assertEquals(DAVE, sortedStrings[2]);
        assertEquals(DAVID, sortedStrings[3]);
        assertEquals(JOY, sortedStrings[4]);
        assertEquals(KENNY, sortedStrings[5]);
        assertEquals(KEVIN, sortedStrings[6]);
        assertEquals(KRISTINA, sortedStrings[7]);
        assertEquals(LINCOLN, sortedStrings[8]);
        assertEquals(MATT, sortedStrings[9]);
        assertEquals(MATTHEW, sortedStrings[10]);
        assertEquals(MEGAN, sortedStrings[11]);
        assertEquals(MELISSA, sortedStrings[12]);
        assertEquals(SARA, sortedStrings[13]);
        assertEquals(STUART, sortedStrings[14]);
    }

    @Test
    public void testDescending() {
        String[] sortedStrings = this.sorter.sort(unsortedStrings, RecursiveSorter.SortOrder.DESCENDING);

        assertEquals(CASEY, sortedStrings[14]);
        assertEquals(CHANNING, sortedStrings[13]);
        assertEquals(DAVE, sortedStrings[12]);
        assertEquals(DAVID, sortedStrings[11]);
        assertEquals(JOY, sortedStrings[10]);
        assertEquals(KENNY, sortedStrings[9]);
        assertEquals(KEVIN, sortedStrings[8]);
        assertEquals(KRISTINA, sortedStrings[7]);
        assertEquals(LINCOLN, sortedStrings[6]);
        assertEquals(MATT, sortedStrings[5]);
        assertEquals(MATTHEW, sortedStrings[4]);
        assertEquals(MEGAN, sortedStrings[3]);
        assertEquals(MELISSA, sortedStrings[2]);
        assertEquals(SARA, sortedStrings[1]);
        assertEquals(STUART, sortedStrings[0]);
    }
}