package com.learnjava.topic3.arraysandstrings;

public class RegexDemo {
    public static void main(String[] args) {
        System.out.println("9876543210".matches("\\d{10}"));
        System.out.println("a1b22".replaceAll("\\d+", "#"));
        System.out.println("I   love  Java".split("\\s+").length);
    }
}
// Output:
// true
// a#b#
// 3
