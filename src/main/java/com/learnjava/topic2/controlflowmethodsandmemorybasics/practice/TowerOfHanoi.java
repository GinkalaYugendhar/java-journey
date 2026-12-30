package com.learnjava.topic2.controlflowmethodsandmemorybasics.practice;

public class TowerOfHanoi {
    static void move(int n, char from, char to, char via) {
        if (n == 0) return;
        move(n - 1, from, via, to);
        System.out.println("Disk " + n + ": " + from + " to " + to);
        move(n - 1, via, to, from);
    }

    public static void main(String[] args) {
        move(2, 'A', 'C', 'B');
    }
}
// Output:
// Disk 1: A to B
// Disk 2: A to C
// Disk 1: B to C