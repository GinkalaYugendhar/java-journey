package com.learnjava.topic1.setupandlanguagebasics;

public class OperatorsDemo {
    public static void main(String[] args) {
        int a = 17;
        int b = 5;
        System.out.println("Sum: " + (a + b));
        System.out.println("Difference: " + (a - b));
        System.out.println("Product: " + (a * b));
        System.out.println("Quotient: " + (a / b));
        System.out.println("Remainder: " + (a % b));
        System.out.println("Exact: " + (a / 5.0));
        System.out.println(a > b && b > 0);

        int x = 5;
        System.out.println(x++);   // shows old value
        System.out.println(++x);   // adds first
    }
}
