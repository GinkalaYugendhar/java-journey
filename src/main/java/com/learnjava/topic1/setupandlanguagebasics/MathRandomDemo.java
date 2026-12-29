package com.learnjava.topic1.setupandlanguagebasics;

import java.util.Random;

public class MathRandomDemo {
    public static void main(String[] args) {
        System.out.println(Math.max(4, 9));
        System.out.println(Math.pow(2, 10));
        System.out.println(Math.sqrt(49));
        System.out.println(Math.round(4.6));

        Random random = new Random();
        int dice = random.nextInt(1, 7);   // 1 to 6
        System.out.println("Dice: " + dice);
    }
}
