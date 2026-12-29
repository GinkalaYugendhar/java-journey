package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class DaysConverter {
    public static void main(String[] args) {
        int days = new Scanner(System.in).nextInt();
        int years = days / 365;
        int weeks = days % 365 / 7;
        int left = days % 365 % 7;
        System.out.println(years + " years " + weeks + " weeks " + left + " days");
    }
}
// Input: 400    Output: 1 years 5 weeks 0 days