package com.learnjava.topic3.arraysandstrings.practice;

public class SecondLargest {
    public static void main(String[] args) {
        int[] a = {10, 40, 30, 40};
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int x : a) {
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second && x < first) {
                second = x;
            }
        }
        System.out.println(second);
    }
}
// Output: 30