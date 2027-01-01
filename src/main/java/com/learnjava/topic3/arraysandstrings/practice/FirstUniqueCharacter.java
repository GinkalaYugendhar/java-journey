package com.learnjava.topic3.arraysandstrings.practice;

import java.util.Scanner;

public class FirstUniqueCharacter {
    public static void main(String[] args) {
        String s = new Scanner(System.in).next();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (s.indexOf(c) == s.lastIndexOf(c)) {
                System.out.println(c);
                return;
            }
        }
        System.out.println("None");
    }
}
// Input: swiss    Output: w