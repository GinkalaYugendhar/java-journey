package com.learnjava.topic3.arraysandstrings;

import java.util.Arrays;

public class ArrayCopyDemo {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] same = a;                          // not a copy
        int[] copy = Arrays.copyOf(a, a.length); // real copy
        a[0] = 99;
        System.out.println(same[0] + " " + copy[0]);

        int[][] grid = {{1, 2}, {3, 4}};
        int[][] shallow = grid.clone();
        int[][] deep = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) deep[i] = grid[i].clone();
        grid[0][0] = 50;
        System.out.println(shallow[0][0] + " " + deep[0][0]);
    }
}
// Output:
// 99 1
// 50 1