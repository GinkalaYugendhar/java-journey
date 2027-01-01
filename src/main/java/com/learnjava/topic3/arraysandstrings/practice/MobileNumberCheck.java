package com.learnjava.topic3.arraysandstrings.practice;

import java.util.Scanner;

public class MobileNumberCheck {
    public static void main(String[] args) {
        String phone = new Scanner(System.in).next();
        boolean valid = phone.matches("[6-9]\\d{9}");
        System.out.println(valid ? "Looks valid" : "Not valid");
    }
}
// Input: 9876543210    Output: Looks valid