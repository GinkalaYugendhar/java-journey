package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + n * i);
        }
    }
}
// Input: 5    Output: 5 x 1 = 5 ... 5 x 10 = 50