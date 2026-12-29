package com.learnjava.topic1.setupandlanguagebasics;

import com.learnjava.topic1.setupandlanguagebasics.util.Temperature;

public class TemperatureApp {
    public static void main(String[] args) {
        double result = Temperature.toFahrenheit(37);
        System.out.printf("37 C = %.2f F%n", result);
    }
}