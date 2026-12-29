package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class SafeAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        double average = ((long) a + b) / 2.0;
        System.out.printf("%.2f%n", average);
    }
}
// Input: 2000000000 2100000000    Output: 2050000000.00
