package com.assignment1.main.algorithms;

import com.assignment1.main.utils.Metrics;
import java.util.Arrays;

public class MergeSort {

    public static void sort(int[] array, Metrics metrics, int depth) {
        metrics.updateDepth(depth);
        if (array.length <= 1) return;

        int mid = array.length / 2;
        int[] left = Arrays.copyOfRange(array, 0, mid);
        int[] right = Arrays.copyOfRange(array, mid, array.length);
        metrics.incAllocations();

        sort(left, metrics, depth + 1);
        sort(right, metrics, depth + 1);

        merge(array, left, right, metrics);
    }

    private static void merge(int[] array, int[] left, int[] right, Metrics metrics) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            metrics.incComparisons();
            if (left[i] <= right[j]) {
                array[k++] = left[i++];
            } else {
                array[k++] = right[j++];
            }
            metrics.incAllocations();
        }
        while (i < left.length) { array[k++] = left[i++]; metrics.incAllocations(); }
        while (j < right.length) { array[k++] = right[j++]; metrics.incAllocations(); }
    }
}
