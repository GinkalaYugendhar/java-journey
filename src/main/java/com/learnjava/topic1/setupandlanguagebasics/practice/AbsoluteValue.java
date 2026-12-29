package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class AbsoluteValue {
    public static void main(String[] args) {
        int x = new Scanner(System.in).nextInt();
        System.out.println(x < 0 ? -x : x);
    }
}
// Input: -8    Output: 8
