package com.learnjava.topic2.controlflowmethodsandmemorybasics.util;

public class MathUtils {
    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(double a, double b) {   // overloading
        return a + b;
    }

    public static int total(int... values) {         // varargs
        int sum = 0;
        for (int v : values) sum += v;
        return sum;
    }
}