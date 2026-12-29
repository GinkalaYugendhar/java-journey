package com.learnjava.topic1.setupandlanguagebasics.practice;

public class AddArguments {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Give two numbers");
            return;
        }
        System.out.println(Integer.parseInt(args[0]) + Integer.parseInt(args[1]));
    }
}
// Arguments: 5 7    Output: 12
