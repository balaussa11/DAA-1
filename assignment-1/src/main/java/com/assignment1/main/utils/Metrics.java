package com.assignment1.main.utils;

public class Metrics {
    private long comparisons = 0;
    private long allocations = 0;
    private int maxDepth = 0;

    public void incComparisons() { comparisons++; }
    public void incAllocations() { allocations++; }
    public void updateDepth(int depth) { if (depth > maxDepth) maxDepth = depth; }

    public long getComparisons() { return comparisons; }
    public long getAllocations() { return allocations; }
    public int getMaxDepth() { return maxDepth; }

    public void reset() { comparisons = allocations = maxDepth = 0; }
}
