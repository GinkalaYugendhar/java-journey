package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.util.Scanner;

public class BinaryFormat {
    public static void main(String[] args) {
        int x = new Scanner(System.in).nextInt();
        String bits = String.format("%8s", Integer.toBinaryString(x)).replace(' ', '0');
        System.out.println(bits);
    }
}
// Input: 5    Output: 00000101
