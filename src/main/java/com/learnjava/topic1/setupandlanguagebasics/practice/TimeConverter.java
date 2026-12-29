package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class TimeConverter {
    public static void main(String[] args) {
        int total = new Scanner(System.in).nextInt();
        int h = total / 3600;
        int m = total % 3600 / 60;
        int s = total % 60;
        System.out.println(h + "h " + m + "m " + s + "s");
    }
}
// Input: 3725    Output: 1h 2m 5s
