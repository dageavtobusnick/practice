package org.example;

import com.example.geometry.core.Circle;
import com.example.geometry.core.Rectangle;
import com.example.geometry.core.Shape;
import com.example.geometry.core.ShapeRegistry;
import com.example.geometry.core.Triangle;
import com.example.geometry.utils.GeometryFormatter;
import com.example.geometry.utils.ShapeComparer;
import com.example.geometry.utils.UnitConverter;
import com.example.geometry.shapes3d.Cube;
import com.example.geometry.shapes3d.Cylinder;
import com.example.geometry.shapes3d.Shape3D;
import com.example.geometry.shapes3d.Sphere;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 2D shapes ===");
        var registry = new ShapeRegistry();
        registry.register(new Circle(3));
        registry.register(new Rectangle(4, 5));
        registry.register(new Triangle(3, 4, 5));

        for (var s : registry.all()) {
            System.out.println(GeometryFormatter.format(s));
        }
        System.out.printf("Total 2D area = %.3f%n%n", registry.totalArea());

        System.out.println("=== Unit conversion demo ===");
        System.out.printf("5 m = %.2f cm%n",
                UnitConverter.metersToCentimeters(5));
        System.out.printf("250 cm = %.3f m%n%n",
                UnitConverter.centimetersToMeters(250));

        System.out.println("=== 2D comparison ===");
        var shapes = registry.all();
        var cmp = ShapeComparer.compareByArea(shapes.get(0), shapes.get(1));
        System.out.println("Circle vs Rectangle (area): " +
                (cmp < 0 ? "Circle smaller"
                        : cmp > 0 ? "Circle bigger"
                        : "equal"));
        System.out.println();


        System.out.println("=== 3D shapes ===");
        List<Shape3D> shapes3d = List.of(
                new Cube(2),
                new Sphere(3),
                new Cylinder(2, 5)
        );
        for (var s : shapes3d) {
            System.out.printf("%s -> volume=%.3f, surfaceArea=%.3f%n",
                    s.name(), s.volume(), s.surfaceArea());
        }
    }
}