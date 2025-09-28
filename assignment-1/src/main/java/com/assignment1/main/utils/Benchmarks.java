package com.assignment1.main.utils;

import com.assignment1.main.algorithms.*;
import java.awt.Point;
import java.util.Random;
import java.util.Arrays;

public class Benchmarks {

    private static final Random rand = new Random();

    public static void main(String[] args) {
        int[] sizes = {1000, 5000, 10000}; // размеры массивов
        for (int n : sizes) {
            System.out.println("=== n = " + n + " ===");

            benchmarkMergeSort(n);
            benchmarkQuickSort(n);
            benchmarkDeterministicSelect(n);
            benchmarkClosestPair(n);

            System.out.println();
        }
    }

    private static int[] generateRandomArray(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = rand.nextInt(n * 10);
        return arr;
    }

    private static Point[] generateRandomPoints(int n) {
        Point[] points = new Point[n];
        for (int i = 0; i < n; i++) points[i] = new Point(rand.nextInt(n*10), rand.nextInt(n*10));
        return points;
    }

    private static void benchmarkMergeSort(int n) {
        int[] arr = generateRandomArray(n);
        Metrics metrics = new Metrics();
        long start = System.nanoTime();
        MergeSort.sort(arr, metrics, 0); // depth = 0
        long end = System.nanoTime();
        System.out.printf("MergeSort: time=%d ns, depth=%d, comparisons=%d, allocations=%d%n",
                end-start, metrics.getMaxDepth(), metrics.getComparisons(), metrics.getAllocations());
    }

    private static void benchmarkQuickSort(int n) {
        int[] arr = generateRandomArray(n);
        Metrics metrics = new Metrics();
        long start = System.nanoTime();
        QuickSort.sort(arr, metrics, 0);
        long end = System.nanoTime();
        System.out.printf("QuickSort: time=%d ns, depth=%d, comparisons=%d, allocations=%d%n",
                end-start, metrics.getMaxDepth(), metrics.getComparisons(), metrics.getAllocations());
    }

    private static void benchmarkDeterministicSelect(int n) {
        int[] arr = generateRandomArray(n);
        Metrics metrics = new Metrics();
        int k = n / 2; // медиана
        long start = System.nanoTime();
        DeterministicSelect.select(arr, k, metrics, 0);
        long end = System.nanoTime();
        System.out.printf("DeterministicSelect: time=%d ns, depth=%d, comparisons=%d, allocations=%d%n",
                end-start, metrics.getMaxDepth(), metrics.getComparisons(), metrics.getAllocations());
    }

    private static void benchmarkClosestPair(int n) {
        Point[] points = generateRandomPoints(n);
        Metrics metrics = new Metrics();
        long start = System.nanoTime();
        ClosestPair.findClosestPair(points, metrics, 0);
        long end = System.nanoTime();
        System.out.printf("ClosestPair: time=%d ns, depth=%d, comparisons=%d, allocations=%d%n",
                end-start, metrics.getMaxDepth(), metrics.getComparisons(), metrics.getAllocations());
    }
}
