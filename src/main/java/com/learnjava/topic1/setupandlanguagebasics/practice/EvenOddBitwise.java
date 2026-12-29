package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class EvenOddBitwise {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        System.out.println((n & 1) == 0 ? "Even" : "Odd");
    }
}
// Input: 7    Output: Odd
