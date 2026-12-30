package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        int sum = 0;
        for (int t = n; t > 0; t /= 10) {
            int d = t % 10;
            sum += d * d * d;
        }
        System.out.println(sum == n);
    }
}
// Input: 153    Output: true