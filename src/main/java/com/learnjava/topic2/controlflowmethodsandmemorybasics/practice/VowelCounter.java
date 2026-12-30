package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

import java.util.Scanner;

public class VowelCounter {
    public static void main(String[] args) {
        String word = new Scanner(System.in).next().toLowerCase();
        int vowels = 0;
        for (char c : word.toCharArray()) {
            switch (c) {
                case 'a', 'e', 'i', 'o', 'u' -> vowels++;
                default -> { }
            }
        }
        System.out.println(vowels);
    }
}
// Input: Programming    Output: 3