package com.learnjava.topic3.arraysandstrings;

public class StringPoolDemo {
    public static void main(String[] args) {
        String a = "java";
        String b = "java";
        String c = new String("java");
        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a.equals(c));
        a.toUpperCase();              // a itself does not change
        System.out.println(a);
    }
}
// Output:
// true
// false
// true
// java