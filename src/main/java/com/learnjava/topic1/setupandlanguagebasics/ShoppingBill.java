package com.learnjava.topic1.setupandlanguagebasics;

import java.util.Scanner;

public class ShoppingBill {
    static final double TAX_RATE = 0.05;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Item: ");
        String item = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        System.out.print("Quantity: ");
        int quantity = sc.nextInt();

        double subtotal = price * quantity;
        double discount = subtotal >= 100 ? subtotal * 0.10 : 0;
        double tax = (subtotal - discount) * TAX_RATE;
        double total = subtotal - discount + tax;

        System.out.println("----- BILL -----");
        System.out.printf("%s x %d%n", item, quantity);
        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("Discount: %.2f%n", discount);
        System.out.printf("Tax:      %.2f%n", tax);
        System.out.printf("Total:    %.2f%n", total);
    }
}