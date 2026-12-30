package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

import java.util.Scanner;

public class ReverseString {
    static String reverse(String s) {
        return s.isEmpty() ? "" : reverse(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args) {
        System.out.println(reverse(new Scanner(System.in).next()));
    }
}
// Input: java    Output: avaj