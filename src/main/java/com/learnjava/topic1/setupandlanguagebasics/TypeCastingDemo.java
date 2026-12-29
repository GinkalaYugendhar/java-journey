package com.learnjava.topic1.setupandlanguagebasics;

public class TypeCastingDemo {
    public static void main(String[] args) {
        int count = 100;
        double widened = count;              // automatic
        int cut = (int) 9.8;                 // decimal part removed
        byte wrapped = (byte) 130;           // out of byte range
        char next = (char) ('A' + 1);
        int parsed = Integer.parseInt("42");

        System.out.println(widened);
        System.out.println(cut);
        System.out.println(wrapped);
        System.out.println(next);
        System.out.println(parsed + 8);
    }
}