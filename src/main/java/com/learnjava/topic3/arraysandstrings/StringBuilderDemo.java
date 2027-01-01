package com.learnjava.topic3.arraysandstrings;

public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" is fun").insert(0, "Yes, ");
        System.out.println(sb);
        sb.delete(0, 5);
        System.out.println(sb);
        System.out.println(sb.reverse());
    }
}
// Output:
// Yes, Java is fun
// Java is fun
// nuf si avaJ