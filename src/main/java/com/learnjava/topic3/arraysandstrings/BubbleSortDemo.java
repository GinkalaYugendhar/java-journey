package com.learnjava.topic3.arraysandstrings;

import java.util.Arrays;

public class BubbleSortDemo {
    public static void main(String[] args) {
        int[] a = {5, 3, 8, 1};
        for (int end = a.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (a[i] > a[i + 1]) {
                    int temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;      // already sorted
        }
        System.out.println(Arrays.toString(a));
    }
}
// Output: [1, 3, 5, 8]