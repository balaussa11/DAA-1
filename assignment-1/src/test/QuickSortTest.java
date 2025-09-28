package com.assignment1.tests;

import com.assignment1.main.algorithms.QuickSort;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

public class QuickSortTest {

    @Test
    void testRandomArray() {
        int[] arr = {3, 7, 1, 4, 9, 2};
        int[] expected = arr.clone();
        Arrays.sort(expected);

        QuickSort.sort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    void testEmptyArray() {
        int[] arr = {};
        QuickSort.sort(arr);
        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    void testSingleElement() {
        int[] arr = {99};
        QuickSort.sort(arr);
        assertArrayEquals(new int[]{99}, arr);
    }
}
