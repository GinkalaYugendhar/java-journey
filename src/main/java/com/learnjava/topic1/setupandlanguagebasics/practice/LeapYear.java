package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        int y = new Scanner(System.in).nextInt();
        boolean leap = y % 400 == 0 || (y % 4 == 0 && y % 100 != 0);
        System.out.println(leap);
    }
}
// Input: 2028    Output: true