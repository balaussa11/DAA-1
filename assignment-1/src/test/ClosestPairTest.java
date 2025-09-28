package com.assignment1.tests;

import com.assignment1.main.algorithms.ClosestPair;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.awt.Point;

public class ClosestPairTest {

    @Test
    void testSmallSet() {
        Point[] points = {
                new Point(0, 0),
                new Point(1, 1),
                new Point(2, 2),
                new Point(1, 0)
        };

        Point[] pair = ClosestPair.findClosestPair(points);
        double dist = pair[0].distance(pair[1]);
        assertEquals(Math.sqrt(1), dist, 1e-6);
    }

    @Test
    void testTwoPoints() {
        Point[] points = { new Point(5, 5), new Point(5, 6) };
        Point[] pair = ClosestPair.findClosestPair(points);
        assertEquals(1.0, pair[0].distance(pair[1]), 1e-6);
    }
}
