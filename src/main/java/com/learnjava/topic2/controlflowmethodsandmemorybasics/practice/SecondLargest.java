package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

public class SecondLargest {
    public static void main(String[] args) {
        int[] values = {10, 40, 30, 40};
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int x : values) {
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