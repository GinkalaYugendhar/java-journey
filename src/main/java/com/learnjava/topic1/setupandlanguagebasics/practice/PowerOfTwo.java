package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class PowerOfTwo {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        System.out.println(n > 0 && (n & (n - 1)) == 0);
    }
}
// Input: 16    Output: true