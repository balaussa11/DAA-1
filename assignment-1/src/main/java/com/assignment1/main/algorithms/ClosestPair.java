package com.assignment1.main.algorithms;

import com.assignment1.main.utils.Metrics;
import java.awt.Point;
import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static double findClosestPair(Point[] points, Metrics metrics, int depth) {
        metrics.updateDepth(depth);
        Point[] sortedX = points.clone();
        Arrays.sort(sortedX, Comparator.comparingInt(p -> p.x));
        metrics.incAllocations();
        return closest(sortedX, 0, sortedX.length - 1, metrics, depth);
    }

    private static double closest(Point[] px, int left, int right, Metrics metrics, int depth) {
        metrics.updateDepth(depth);
        if (right - left <= 3) {
            double min = Double.MAX_VALUE;
            for (int i = left; i <= right; i++) {
                for (int j = i + 1; j <= right; j++) {
                    metrics.incComparisons();
                    min = Math.min(min, px[i].distance(px[j]));
                }
            }
            return min;
        }

        int mid = (left + right) / 2;
        double dl = closest(px, left, mid, metrics, depth + 1);
        double dr = closest(px, mid + 1, right, metrics, depth + 1);
        double d = Math.min(dl, dr);

        // создаём final копии для лямбды
        double dCopy = d;
        Point midPoint = px[mid];

        Point[] strip = Arrays.stream(px, left, right + 1)
                .filter(p -> Math.abs(p.x - midPoint.x) < dCopy)
                .toArray(Point[]::new);
        metrics.incAllocations();

        Arrays.sort(strip, Comparator.comparingInt(p -> p.y));
        metrics.incAllocations();

        for (int i = 0; i < strip.length; i++) {
            for (int j = i + 1; j < strip.length && j <= i + 7; j++) {
                metrics.incComparisons();
                d = Math.min(d, strip[i].distance(strip[j]));
            }
        }
        return d;
    }
}
