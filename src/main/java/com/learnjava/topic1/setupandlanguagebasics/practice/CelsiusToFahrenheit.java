package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double c = sc.nextDouble();
        System.out.printf("%.2f%n", c * 9 / 5 + 32);
    }
}
// Input: 37    Output: 98.60