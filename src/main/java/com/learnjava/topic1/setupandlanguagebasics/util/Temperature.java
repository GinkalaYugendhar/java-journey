package com.learnjava.topic1.setupandlanguagebasics.util;

/** Temperature conversion helpers. */
public class Temperature {
    /**
     * @param celsius temperature in Celsius
     * @return temperature in Fahrenheit
     */
    public static double toFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }
}