package com.learnjava.topic2.controlflowmethodsandmemorybasics;

public class LoopsDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        int n = 4821;
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        System.out.println("Digit sum: " + sum);

        int count = 0;
        do {
            count++;
        } while (count < 3);
        System.out.println("Count: " + count);

        int[] numbers = {4, 7, 9};
        for (int x : numbers) {
            System.out.print(x + " ");
        }
    }
}
// Output:
// 1 2 3 4 5
// Digit sum: 15
// Count: 3
// 4 7 9
