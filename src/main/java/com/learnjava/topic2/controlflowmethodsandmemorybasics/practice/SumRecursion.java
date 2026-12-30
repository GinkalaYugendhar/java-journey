package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

import java.util.Scanner;

public class SumRecursion {
    static int sum(int n) {
        return n == 0 ? 0 : n + sum(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(sum(new Scanner(System.in).nextInt()));
    }
}
// Input: 10    Output: 55