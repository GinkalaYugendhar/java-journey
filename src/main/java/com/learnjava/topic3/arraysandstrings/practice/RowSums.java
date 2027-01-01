package com.learnjava.topic3.arraysandstrings.practice;

public class RowSums {
    public static void main(String[] args) {
        int[][] table = {{1, 2}, {3, 4, 5}};
        for (int[] row : table) {
            int sum = 0;
            for (int x : row) sum += x;
            System.out.println(sum);
        }
    }
}
// Output:
// 3
// 12