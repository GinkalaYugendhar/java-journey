package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class LastDigit {
    public static void main(String[] args) {
        int x = new Scanner(System.in).nextInt();
        System.out.println(Math.abs(x % 10));
    }
}
// Input: -47    Output: 7