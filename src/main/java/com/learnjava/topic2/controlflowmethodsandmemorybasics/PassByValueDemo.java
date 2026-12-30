package com.learnjava.topic2.controlflowmethodsandmemorybasics;

public class PassByValueDemo {
    static void change(int x, int[] data) {
        x = 100;
        data[0] = 100;
        data = new int[]{7};
    }

    public static void main(String[] args) {
        int number = 1;
        int[] values = {1};
        change(number, values);
        System.out.println(number + " " + values[0]);
    }
}
// Output: 1 100