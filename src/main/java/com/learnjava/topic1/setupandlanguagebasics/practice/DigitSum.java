package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class DigitSum {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        System.out.println(n / 100 + n / 10 % 10 + n % 10);
    }
}
// Input: 482    Output: 14
