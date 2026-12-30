package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

import java.util.Scanner;

public class ClimbingStairs {
    static int ways(int n) {
        return n <= 1 ? 1 : ways(n - 1) + ways(n - 2);
    }

    public static void main(String[] args) {
        System.out.println(ways(new Scanner(System.in).nextInt()));
    }
}
// Input: 4    Output: 5