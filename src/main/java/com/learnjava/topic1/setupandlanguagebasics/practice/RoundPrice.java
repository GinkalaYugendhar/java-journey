package com.learnjava.topic1.setupandlanguagebasics.practice;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class RoundPrice {
    public static void main(String[] args) {
        String text = new Scanner(System.in).next();
        BigDecimal price = new BigDecimal(text).setScale(2, RoundingMode.HALF_UP);
        System.out.println(price);
    }
}
// Input: 12.345    Output: 12.35