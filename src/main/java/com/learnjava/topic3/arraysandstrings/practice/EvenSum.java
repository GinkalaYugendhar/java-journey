package com.learnjava.topic3.arraysandstrings.practice;

public class EvenSum {
    public static void main(String[] args) {
        int[] a = {12, 45, 7, 30};
        int sum = 0;
        for (int x : a) {
            if (x % 2 == 0) sum += x;
        }
        System.out.println(sum);
    }
}
// Output: 42