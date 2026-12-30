package com.learnjava.topic2.controlflowmethodsandmemorybasics;

public class ScopeDemo {
    static int created = 0;   // shared by all objects
    private int value = 10;   // one per object

    void setValue(int value) {
        this.value = value;   // field = parameter
    }

    public static void main(String[] args) {
        ScopeDemo demo = new ScopeDemo();
        created++;
        demo.setValue(25);
        System.out.println(demo.value + " " + created);
    }
}
// Output: 25 1