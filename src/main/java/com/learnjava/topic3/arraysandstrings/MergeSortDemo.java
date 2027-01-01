package com.learnjava.topic3.arraysandstrings;

import java.util.Arrays;

public class MergeSortDemo {
    static void sort(int[] a, int low, int high) {
        if (low >= high) return;
        int mid = low + (high - low) / 2;
        sort(a, low, mid);
        sort(a, mid + 1, high);
        int[] left = Arrays.copyOfRange(a, low, mid + 1);
        int[] right = Arrays.copyOfRange(a, mid + 1, high + 1);
        int i = 0, j = 0, k = low;
        while (i < left.length && j < right.length) {
            a[k++] = left[i] <= right[j] ? left[i++] : right[j++];
        }
        while (i < left.length) a[k++] = left[i++];
        while (j < right.length) a[k++] = right[j++];
    }

    public static void main(String[] args) {
        int[] a = {38, 27, 43, 3, 9};
        sort(a, 0, a.length - 1);
        System.out.println(Arrays.toString(a));
    }
}
// Output: [3, 9, 27, 38, 43]