package com.learnjava.topic3.arraysandstrings;

public class SearchingDemo {
    static int linear(int[] a, int key) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key) return i;
        }
        return -1;
    }

    static int binary(int[] a, int key) {    // array must be sorted
        int low = 0, high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] == key) return mid;
            if (a[mid] < key) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] a = {2, 5, 8, 12, 23, 38};
        System.out.println(linear(a, 23));
        System.out.println(binary(a, 8));
        System.out.println(binary(a, 7));
    }
}
// Output:
// 4
// 2
// -1