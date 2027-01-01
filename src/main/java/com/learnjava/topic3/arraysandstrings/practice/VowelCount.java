package com.learnjava.topic3.arraysandstrings.practice;

import java.util.Scanner;

public class VowelCount {
    public static void main(String[] args) {
        String text = new Scanner(System.in).nextLine().toLowerCase();
        int vowels = 0;
        for (char c : text.toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) vowels++;
        }
        System.out.println(vowels);
    }
}
// Input: Java is easy to learn    Output: 8