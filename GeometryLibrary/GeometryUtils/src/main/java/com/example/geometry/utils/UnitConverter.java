package com.example.geometry.utils;

public final class UnitConverter {
    private UnitConverter() {}

    public static double metersToCentimeters(double m) {
        return m * 100;
    }

    public static double centimetersToMeters(double cm) {
        return cm / 100;
    }

    public static double metersToInches(double m) {
        return m * 39.3701;
    }
}
