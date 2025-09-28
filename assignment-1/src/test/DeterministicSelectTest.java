package com.assignment1.tests;

import com.assignment1.main.algorithms.DeterministicSelect;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

public class DeterministicSelectTest {

    @Test
    void testRandomArray() {
        int[] arr = {8, 3, 2, 7, 4, 6, 5};
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        for (int k = 0; k < arr.length; k++) {
            int selected = DeterministicSelect.select(arr.clone(), k);
            assertEquals(sorted[k], selected);
        }
    }

    @Test
    void testSingleElement() {
        int[] arr = {42};
        assertEquals(42, DeterministicSelect.select(arr, 0));
    }
}
