package com.assignment1.main.algorithms;

import com.assignment1.main.utils.Metrics;
import java.util.Arrays;

public class DeterministicSelect {

    public static int select(int[] array, int k, Metrics metrics, int depth) {
        metrics.updateDepth(depth);
        if (array.length == 1) return array[0];

        int pivot = medianOfMedians(array, metrics);
        int[] lows = Arrays.stream(array).filter(x -> x < pivot).toArray();
        int[] highs = Arrays.stream(array).filter(x -> x > pivot).toArray();
        int countPivot = (int) Arrays.stream(array).filter(x -> x == pivot).count();
        metrics.incAllocations();

        if (k < lows.length) return select(lows, k, metrics, depth + 1);
        else if (k < lows.length + countPivot) return pivot;
        else return select(highs, k - lows.length - countPivot, metrics, depth + 1);
    }

    private static int medianOfMedians(int[] array, Metrics metrics) {
        if (array.length <= 5) {
            Arrays.sort(array);
            metrics.incAllocations();
            return array[array.length / 2];
        }

        int numMedians = (int) Math.ceil(array.length / 5.0);
        int[] medians = new int[numMedians];
        for (int i = 0; i < numMedians; i++) {
            int start = i * 5;
            int end = Math.min(start + 5, array.length);
            int[] group = Arrays.copyOfRange(array, start, end);
            Arrays.sort(group);
            metrics.incAllocations();
            medians[i] = group[group.length / 2];
        }

        return select(medians, medians.length / 2, metrics, 0);
    }
}
