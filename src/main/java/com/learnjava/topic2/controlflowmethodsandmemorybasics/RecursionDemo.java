package com.learnjava.topic2.controlflowmethodsandmemorybasics;

public class RecursionDemo {
    static long factorial(int n) {
        return n <= 1 ? 1 : n * factorial(n - 1);
    }

    static int fibonacci(int n) {
        return n <= 1 ? n : fibonacci(n - 1) + fibonacci(n - 2);
    }

    static int search(int[] a, int key, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        if (a[mid] == key) return mid;
        return key < a[mid]
                ? search(a, key, low, mid - 1)
                : search(a, key, mid + 1, high);
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
        System.out.println(fibonacci(10));
        int[] sorted = {2, 5, 8, 12, 23, 38};
        System.out.println(search(sorted, 23, 0, sorted.length - 1));
    }
}
// Output:
// 120
// 55
// 4