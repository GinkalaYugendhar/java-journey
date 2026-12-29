package com.learnjava.topic1.setupandlanguagebasics;

public class LiteralsDemo {
    public static void main(String[] args) {
        int decimal = 26;
        int binary = 0b11010;
        int octal = 032;
        int hex = 0x1A;

        System.out.println(decimal + " " + binary + " " + octal + " " + hex);
        System.out.println(Integer.toBinaryString(decimal));
        System.out.println(Integer.toOctalString(decimal));
        System.out.println(Integer.toHexString(decimal));
    }
}