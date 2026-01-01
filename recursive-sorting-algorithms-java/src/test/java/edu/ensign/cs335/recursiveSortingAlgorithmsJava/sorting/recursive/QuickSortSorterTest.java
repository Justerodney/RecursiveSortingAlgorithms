package edu.ensign.cs335.recursiveSortingAlgorithmsJava.sorting.recursive;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Class: CS335
 * Unit tests for the QuickSortSorter.
 *
 * PLEASE DO NOT MODIFY THESE TESTS.
 */
public class QuickSortSorterTest extends Assertions {

    private final String FIFTEEN = "15";
    private final String NINETY_NINE = "99";
    private final String NINETY_THREE = "93";
    private final String THIRTY_FOUR = "34";
    private final String ONE = "1";
    private final String FORTY_FIVE = "45";
    private final String ONE_THOUSAND = "1000";
    private final String EIGHT_HUNDRED_TWENTY_THREE = "823";
    private final String NINE_HUNDRED_NINETY_NINE = "999";
    private final String ONE_HUNDRED_TWENTY_THREE = "123";
    private final String SIXTY_SEVEN = "67";
    private final String FORTY_FIVE_A = "45";
    private final String THIRTEEN = "13";
    private final String FOURTEEN = "14";
    private final String FOUR_HUNDRED_THIRTY_FIVE = "435";

    private final RecursiveSorter sorter = new QuickSortSorter();

    private static String[] strings;

    @BeforeEach
    public void setup() {
        strings = new String[]{FIFTEEN, NINETY_NINE, NINETY_THREE, THIRTY_FOUR, ONE, FORTY_FIVE, ONE_THOUSAND, EIGHT_HUNDRED_TWENTY_THREE
        , NINE_HUNDRED_NINETY_NINE, ONE_HUNDRED_TWENTY_THREE, SIXTY_SEVEN, FORTY_FIVE_A, THIRTEEN, FOURTEEN, FOUR_HUNDRED_THIRTY_FIVE};
    }

    @Test
    public void testSortWithNullSortOrderArg() {
        assertThrows(IllegalArgumentException.class, () -> sorter.sort(strings, null));
    }

    @Test
    public void tetSortWithEmptyListArg() {
        String[] strings = new String[0];

        assertThrows(IllegalArgumentException.class, () -> sorter.sort(strings, null));
    }

    @Test
    public void testSortWithNullArrayArg() {
        assertThrows(IllegalArgumentException.class, () -> sorter.sort(null, RecursiveSorter.SortOrder.ASCENDING));
    }

    @Test
    public void testSortAscending() {
        this.sorter.sort(strings, RecursiveSorter.SortOrder.ASCENDING);

        assertEquals(ONE, strings[0]);
        assertEquals(ONE_THOUSAND, strings[1]);
        assertEquals(ONE_HUNDRED_TWENTY_THREE, strings[2]);
        assertEquals(THIRTEEN, strings[3]);
        assertEquals(FOURTEEN, strings[4]);
        assertEquals(FIFTEEN, strings[5]);
        assertEquals(THIRTY_FOUR, strings[6]);
        assertEquals(FOUR_HUNDRED_THIRTY_FIVE, strings[7]);
        assertEquals(FORTY_FIVE, strings[8]);
        assertEquals(FORTY_FIVE_A, strings[9]);
        assertEquals(SIXTY_SEVEN, strings[10]);
        assertEquals(EIGHT_HUNDRED_TWENTY_THREE, strings[11]);
        assertEquals(NINETY_THREE, strings[12]);
        assertEquals(NINETY_NINE, strings[13]);
        assertEquals(NINE_HUNDRED_NINETY_NINE, strings[14]);
    }

    @Test
    public void testSortDescending() {
        this.sorter.sort(strings, RecursiveSorter.SortOrder.DESCENDING);
        assertEquals(ONE, strings[14]);
        assertEquals(ONE_THOUSAND, strings[13]);
        assertEquals(ONE_HUNDRED_TWENTY_THREE, strings[12]);
        assertEquals(THIRTEEN, strings[11]);
        assertEquals(FOURTEEN, strings[10]);
        assertEquals(FIFTEEN, strings[9]);
        assertEquals(THIRTY_FOUR, strings[8]);
        assertEquals(FOUR_HUNDRED_THIRTY_FIVE, strings[7]);
        assertEquals(FORTY_FIVE, strings[6]);
        assertEquals(FORTY_FIVE_A, strings[5]);
        assertEquals(SIXTY_SEVEN, strings[4]);
        assertEquals(EIGHT_HUNDRED_TWENTY_THREE, strings[3]);
        assertEquals(NINETY_THREE, strings[2]);
        assertEquals(NINETY_NINE, strings[1]);
        assertEquals(NINE_HUNDRED_NINETY_NINE, strings[0]);
    }
}