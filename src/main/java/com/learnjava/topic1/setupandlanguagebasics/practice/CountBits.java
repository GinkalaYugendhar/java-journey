package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class CountBits {
    public static void main(String[] args) {
        int x = new Scanner(System.in).nextInt();
        System.out.println(Integer.bitCount(x));
    }
}
// Input: 13    Output: 3