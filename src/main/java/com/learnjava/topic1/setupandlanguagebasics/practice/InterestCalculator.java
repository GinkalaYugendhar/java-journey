package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class InterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double principal = sc.nextDouble();
        double rate = sc.nextDouble();
        double years = sc.nextDouble();
        double simple = principal * rate * years / 100;
        double compound = principal * Math.pow(1 + rate / 100, years) - principal;
        System.out.printf("SI %.2f CI %.2f%n", simple, compound);
    }
}
// Input: 1000 10 2    Output: SI 200.00 CI 210.00