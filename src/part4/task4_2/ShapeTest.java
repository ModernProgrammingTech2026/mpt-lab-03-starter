/**
 * Практика 3, Часть 4, Задание 4.2: Демонстрация фигур и полиморфизма.
 */
package part4.task4_2;

import java.util.ArrayList;
import java.util.List;

public class ShapeTest {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle("красный", 5));
        shapes.add(new Rectangle("синий", 4, 6));
        shapes.add(new Square("зелёный", 5));
        shapes.add(new Circle("жёлтый", 3));

        System.out.println("=== Все фигуры ===");
        for (Shape s : shapes) {
            s.draw();
            System.out.println("  " + s);
        }

        System.out.println("\n=== Сортировка по площади ===");
        shapes.sort(Shape::compareArea);
        shapes.forEach(System.out::println);

        System.out.println("\n=== Только круги ===");
        for (Shape s : shapes) {
            if (s instanceof Circle c) {
                System.out.println("Круг: " + c);
            }
        }

        // Задание для студента: в цикле ниже вывести только фигуры с площадью больше 10 (s.area() > 10)
        System.out.println("\n=== Фигуры с площадью > 10 ===");
        for (Shape s : shapes) {
            // СТУДЕНТ: добавьте одну строку: if (s.area() > 10) System.out.println(s);
        }

        double totalArea = shapes.stream().mapToDouble(Shape::area).sum();
        System.out.printf("%nОбщая площадь: %.2f%n", totalArea);
    }
}
