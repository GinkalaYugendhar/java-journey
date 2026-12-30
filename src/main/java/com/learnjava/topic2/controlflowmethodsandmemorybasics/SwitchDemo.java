package com.learnjava.topic2.controlflowmethodsandmemorybasics;

public class SwitchDemo {
    public static void main(String[] args) {
        int day = 6;
        String type = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid";
        };
        System.out.println(type);

        Object value = 42;
        String info = switch (value) {
            case Integer i when i > 10 -> "Big number " + i;
            case Integer i -> "Number " + i;
            case String s -> "Text " + s;
            default -> "Other";
        };
        System.out.println(info);
    }
}
// Output:
// Weekend
// Big number 42