package com.learnjava.topic3.arraysandstrings;

public class StringMethodsDemo {
    public static void main(String[] args) {
        String s = "Hello Java";
        System.out.println(s.length());
        System.out.println(s.charAt(0));
        System.out.println(s.substring(6));
        System.out.println(s.indexOf('J'));
        System.out.println(s.toUpperCase());
        System.out.println(s.replace('a', 'o'));
    }
}
// Output:
// 10
// H
// Java
// 6
// HELLO JAVA
// Hello Jovo