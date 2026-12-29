package com.learnjava.topic1.setupandlanguagebasics;

public class BitwiseTernaryDemo {
    public static void main(String[] args) {
        int a = 5;   // 0101
        int b = 3;   // 0011
        System.out.println(a & b);
        System.out.println(a | b);
        System.out.println(a ^ b);
        System.out.println(~a);
        System.out.println(a << 1);
        System.out.println(a >> 1);
        System.out.println(-16 >>> 28);

        String parity = (a & 1) == 0 ? "Even" : "Odd";
        System.out.println(a + " is " + parity);
    }
}