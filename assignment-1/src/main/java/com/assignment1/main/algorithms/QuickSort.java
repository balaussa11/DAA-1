package com.assignment1.main.algorithms;

import com.assignment1.main.utils.Metrics;
import java.util.Random;

public class QuickSort {

    private static final Random rand = new Random();

    public static void sort(int[] array, Metrics metrics, int depth) {
        metrics.updateDepth(depth);
        quickSort(array, 0, array.length - 1, metrics, depth);
    }

    private static void quickSort(int[] array, int low, int high, Metrics metrics, int depth) {
        metrics.updateDepth(depth);
        while (low < high) {
            int pivotIndex = partition(array, low, high, metrics);
            if (pivotIndex - low < high - pivotIndex) {
                quickSort(array, low, pivotIndex - 1, metrics, depth + 1);
                low = pivotIndex + 1;
            } else {
                quickSort(array, pivotIndex + 1, high, metrics, depth + 1);
                high = pivotIndex - 1;
            }
        }
    }

    private static int partition(int[] array, int low, int high, Metrics metrics) {
        int pivotIndex = low + rand.nextInt(high - low + 1);
        swap(array, pivotIndex, high, metrics);
        int pivot = array[high];
        int i = low;
        for (int j = low; j < high; j++) {
            metrics.incComparisons();
            if (array[j] <= pivot) swap(array, i++, j, metrics);
        }
        swap(array, i, high, metrics);
        return i;
    }

    private static void swap(int[] array, int i, int j, Metrics metrics) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
        metrics.incAllocations();
    }
}
