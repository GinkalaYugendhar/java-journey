package com.learnjava.topic3.arraysandstrings.practice;

import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        String word = new Scanner(System.in).next().toLowerCase();
        String reversed = new StringBuilder(word).reverse().toString();
        System.out.println(word.equals(reversed) ? "Palindrome" : "Not palindrome");
    }
}
// Input: Madam    Output: Palindrome