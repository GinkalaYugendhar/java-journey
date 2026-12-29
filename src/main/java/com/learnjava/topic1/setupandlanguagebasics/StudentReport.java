package com.learnjava.topic1.setupandlanguagebasics;

import java.util.Scanner;

public class StudentReport {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Three marks: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();

        int total = m1 + m2 + m3;
        double average = total / 3.0;
        String result = m1 >= 40 && m2 >= 40 && m3 >= 40 ? "Pass" : "Fail";

        System.out.printf("%s | Total %d | Average %.2f | %s%n",
                name, total, average, result);
    }
}
