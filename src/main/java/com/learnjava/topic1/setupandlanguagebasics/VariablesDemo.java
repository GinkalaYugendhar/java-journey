package com.learnjava.topic1.setupandlanguagebasics;

public class VariablesDemo {
    static final String COLLEGE = "City College";   // constant

    public static void main(String[] args) {
        byte semester = 3;
        short year = 2026;
        int age = 21;
        long population = 8_000_000_000L;
        float height = 5.5f;
        double fees = 45000.75;
        char grade = 'A';
        boolean passed = true;
        String name = "Asha";
        var city = "Pune";      // type inferred as String

        System.out.println(name + ", " + age + ", " + city);
        System.out.println(COLLEGE + " semester " + semester + " of " + year);
        System.out.println("Population: " + population);
        System.out.println("Height: " + height + ", Fees: " + fees);
        System.out.println("Grade: " + grade + ", Passed: " + passed);
    }
}