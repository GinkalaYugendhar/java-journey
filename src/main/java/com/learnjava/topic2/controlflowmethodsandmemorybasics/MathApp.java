package com.learnjava.topic2.controlflowmethodsandmemorybasics;

import com.learnjava.topic2.controlflowmethodsandmemorybasics.util.MathUtils;

public class MathApp {
    public static void main(String[] args) {
        System.out.println(MathUtils.add(2, 3));
        System.out.println(MathUtils.add(2.5, 3.0));
        System.out.println(MathUtils.total(10, 20, 30));
    }
}
// Output:
// 5
// 5.5
// 60