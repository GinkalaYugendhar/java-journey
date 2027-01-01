package com.learnjava.topic3.arraysandstrings;

import java.util.Arrays;

public class JaggedArrayDemo {
    public static void main(String[] args) {
        int[][] jagged = new int[3][];
        for (int r = 0; r < jagged.length; r++) {
            jagged[r] = new int[r + 1];
            for (int c = 0; c <= r; c++) jagged[r][c] = c + 1;
        }
        System.out.println(Arrays.deepToString(jagged));
    }
}
// Output: [[1], [1, 2], [1, 2, 3]]