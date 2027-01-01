package com.learnjava.topic3.arraysandstrings.practice;

public class SortedCheck {
    public static void main(String[] args) {
        int[] a = {2, 5, 5, 9};
        boolean sorted = true;
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) {
                sorted = false;
                break;
            }
        }
        System.out.println(sorted);
    }
}
// Output: true