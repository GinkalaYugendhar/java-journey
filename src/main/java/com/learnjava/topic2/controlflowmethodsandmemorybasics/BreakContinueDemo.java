package com.learnjava.topic2.controlflowmethodsandmemorybasics;

public class BreakContinueDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) continue;
            if (i > 7) break;
            System.out.print(i + " ");
        }
        System.out.println();

        search:
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i * j == 12) {
                    System.out.println(i + " x " + j);
                    break search;
                }
            }
        }
    }
}
// Output:
// 1 3 5 7
// 3 x 4