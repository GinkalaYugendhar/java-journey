package com.learnjava.topic3.arraysandstrings.practice;

import java.util.Scanner;

public class WordCount {
    public static void main(String[] args) {
        String text = new Scanner(System.in).nextLine().strip();
        int words = text.isEmpty() ? 0 : text.split("\\s+").length;
        System.out.println(words);
    }
}
// Input: Java is easy to learn    Output: 5