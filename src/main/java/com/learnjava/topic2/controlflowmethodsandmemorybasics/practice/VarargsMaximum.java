package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

public class VarargsMaximum {
    static int max(int first, int... rest) {
        int best = first;
        for (int v : rest) best = Math.max(best, v);
        return best;
    }

    public static void main(String[] args) {
        System.out.println(max(4, 9, 2));
    }
}
// Output: 9