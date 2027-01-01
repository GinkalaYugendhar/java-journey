package com.learnjava.topic3.arraysandstrings.practice;

public class CountOccurrences {
    public static void main(String[] args) {
        int[] a = {2, 5, 5, 9};
        int key = 5, count = 0;
        for (int x : a) {
            if (x == key) count++;
        }
        System.out.println(count);
    }
}
// Output: 2