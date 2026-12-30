package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        int n = new Scanner(System.in).nextInt();
        int reversed = 0;
        for (int t = n; t > 0; t /= 10) {
            reversed = reversed * 10 + t % 10;
        }
        System.out.println(reversed == n ? "Palindrome" : "Not palindrome");
    }
}
// Input: 1221    Output: Palindrome