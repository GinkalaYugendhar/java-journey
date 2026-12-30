package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        long a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            long next = a + b;
            a = b;
            b = next;
        }
    }
}
// Input: 7    Output: 0 1 1 2 3 5 8