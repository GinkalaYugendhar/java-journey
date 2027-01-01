package com.learnjava.topic3.arraysandstrings;

public class ArrayBasics {
    public static void main(String[] args) {
        int[] marks = {70, 85, 90, 65};     // create and fill
        marks[1] = 88;                      // change a value
        int total = 0;
        for (int mark : marks) total += mark;
        System.out.println("Count: " + marks.length);
        System.out.println("Total: " + total);
        System.out.println("Average: " + (double) total / marks.length);
    }
}
// Output:
// Count: 4
// Total: 313
// Average: 78.25