package com.learnjava.topic1.setupandlanguagebasics;

import java.math.BigDecimal;

public class PrecisionDemo {
    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE + 1);
        System.out.println(100_000L * 100_000);
        System.out.println(0.1 + 0.2);

        BigDecimal x = new BigDecimal("0.1");
        BigDecimal y = new BigDecimal("0.2");
        System.out.println(x.add(y));
    }
}