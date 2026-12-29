package com.learnjava.topic1.setupandlanguagebasics;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class FastInputDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("First number: ");
        long first = Long.parseLong(br.readLine().trim());
        System.out.print("Second number: ");
        long second = Long.parseLong(br.readLine().trim());

        System.out.println("Sum: " + (first + second));
    }
}