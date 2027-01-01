package com.learnjava.topic3.arraysandstrings;

import java.util.Arrays;

public class ArraysClassDemo {
    public static void main(String[] args) {
        int[] a = {5, 1, 4};
        Arrays.sort(a);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.binarySearch(a, 4));
        int[] b = new int[3];
        Arrays.fill(b, 7);
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.equals(a, b));
    }
}
// Output:
// [1, 4, 5]
// 1
// [7, 7, 7]
// false