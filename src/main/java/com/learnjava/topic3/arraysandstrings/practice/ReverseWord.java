package com.learnjava.topic3.arraysandstrings.practice;

import java.util.Scanner;

public class ReverseWord {
    public static void main(String[] args) {
        String word = new Scanner(System.in).next();
        System.out.println(new StringBuilder(word).reverse());
    }
}
// Input: java    Output: avaj