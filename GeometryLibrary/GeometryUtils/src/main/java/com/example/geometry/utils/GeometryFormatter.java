package com.example.geometry.utils;

import com.example.geometry.core.Shape;
import java.util.Locale;

public final class GeometryFormatter {
    private GeometryFormatter() {}

    public static String format(Shape s) {
        return String.format(Locale.ROOT,
                "%s -> area=%.3f, perimeter=%.3f",
                s.name(), s.area(), s.perimeter());
    }
}
