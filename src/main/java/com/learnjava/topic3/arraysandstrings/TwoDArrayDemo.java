package com.learnjava.topic3.arraysandstrings;

public class TwoDArrayDemo {
    public static void main(String[] args) {
        int[][] table = {{1, 2, 3}, {4, 5, 6}};
        for (int[] row : table) {
            for (int value : row) System.out.print(value + " ");
            System.out.println();
        }
    }
}
// Output:
// 1 2 3
// 4 5 6