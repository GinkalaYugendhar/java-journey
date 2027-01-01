package com.learnjava.topic3.arraysandstrings;

import java.util.Arrays;

public class QuickSortDemo {
    static void sort(int[] a, int low, int high) {
        if (low >= high) return;
        int pivot = a[high];
        int place = low;
        for (int i = low; i < high; i++) {
            if (a[i] < pivot) swap(a, i, place++);
        }
        swap(a, place, high);
        sort(a, low, place - 1);
        sort(a, place + 1, high);
    }

    static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static void main(String[] args) {
        int[] a = {10, 7, 8, 9, 1, 5};
        sort(a, 0, a.length - 1);
        System.out.println(Arrays.toString(a));
    }
}
// Output: [1, 5, 7, 8, 9, 10]