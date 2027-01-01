package com.learnjava.topic3.arraysandstrings;

import com.learnjava.topic3.arraysandstrings.util.ArrayUtils;

public class ArrayApp {
    public static void main(String[] args) {
        int[] values = {4, 9, 2};
        System.out.println(ArrayUtils.max(values));
        System.out.println(ArrayUtils.sum(values));
    }
}
// Output:
// 9
// 15