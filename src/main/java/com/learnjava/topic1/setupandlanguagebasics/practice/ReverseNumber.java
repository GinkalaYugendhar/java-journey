package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        int reversed = n % 10 * 1000 + n / 10 % 10 * 100
                + n / 100 % 10 * 10 + n / 1000;
        System.out.println(reversed);
    }
}
// Input: 1234    Output: 4321
