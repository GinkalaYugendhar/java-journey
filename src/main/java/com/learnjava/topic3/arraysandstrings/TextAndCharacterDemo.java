package com.learnjava.topic3.arraysandstrings;

public class TextAndCharacterDemo {
    public static void main(String[] args) {
        String menu = """
            1. Tea
            2. Coffee
            """;
        System.out.print(menu);
        char c = 'A';
        System.out.println((int) c);
        System.out.println((char) (c + 2));
        String face = "\uD83D\uDE00";
        System.out.println(face.length());
        System.out.println(face.codePointCount(0, face.length()));
    }
}
// Output:
// 1. Tea
// 2. Coffee
// 65
// C
// 2
// 1