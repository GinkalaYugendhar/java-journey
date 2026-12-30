package com.learnjava.topic2.controlflowmethodsandmemorybasics;

public class ReferenceAndNullDemo {
    public static void main(String[] args) {
        int a = 5;
        int b = a;
        b++;
        System.out.println(a + " " + b);

        StringBuilder first = new StringBuilder("hi");
        StringBuilder second = first;
        second.append("!");
        System.out.println(first);

        String name = null;
        System.out.println(name == null ? "No name" : name.length());
        System.out.println("yes".equals(name));
    }
}
// Output:
// 5 6
// hi!
// No name
// false