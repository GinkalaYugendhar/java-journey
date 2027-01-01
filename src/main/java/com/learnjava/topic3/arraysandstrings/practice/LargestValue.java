package com.learnjava.topic3.arraysandstrings.practice;

public class LargestValue {
    public static void main(String[] args) {
        int[] a = {12, 45, 7, 30};
        int max = a[0];
        for (int x : a) {
            if (x > max) max = x;
        }
        System.out.println(max);
    }
}
// Output: 45