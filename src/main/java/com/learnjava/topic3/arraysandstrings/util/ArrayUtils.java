package com.learnjava.topic3.arraysandstrings.util;

public class ArrayUtils {
    public static int max(int[] a) {     // array must not be empty
        int max = a[0];
        for (int x : a) max = Math.max(max, x);
        return max;
    }

    public static int sum(int[] a) {
        int sum = 0;
        for (int x : a) sum += x;
        return sum;
    }
}