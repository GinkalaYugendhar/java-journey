package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class MarksReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int m1 = sc.nextInt(), m2 = sc.nextInt(), m3 = sc.nextInt();
        int total = m1 + m2 + m3;
        System.out.printf("%-10s total=%d avg=%.2f%n", name, total, total / 3.0);
    }
}
// Input: Asha, then 80 70 90
// Output: Asha       total=240 avg=80.00