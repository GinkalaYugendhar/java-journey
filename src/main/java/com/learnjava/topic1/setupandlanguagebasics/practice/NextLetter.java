package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class NextLetter {
    public static void main(String[] args) {
        char c = new Scanner(System.in).next().charAt(0);
        System.out.println((char) (c + 1));
    }
}
// Input: a    Output: b
