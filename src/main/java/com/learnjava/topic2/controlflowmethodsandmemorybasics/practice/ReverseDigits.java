package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

import java.util.Scanner;

public class ReverseDigits {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        int reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + n % 10;
            n /= 10;
        }
        System.out.println(reversed);
    }
}
// Input: 1234    Output: 4321