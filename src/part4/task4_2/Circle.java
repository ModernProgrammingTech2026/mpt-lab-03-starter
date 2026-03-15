/**
 * Практика 3, Часть 4, Задание 4.2: Circle extends Shape.
 */
package part4.task4_2;

public class Circle extends Shape {
    private final double radius;

    public Circle(String color, double radius) {
        super(color);
        if (radius <= 0) throw new IllegalArgumentException("Радиус должен быть > 0");
        this.radius = radius;
    }

    @Override
    public double area() { return Math.PI * radius * radius; }

    @Override
    public double perimeter() { return 2 * Math.PI * radius; }

    @Override
    public void draw() {
        System.out.println("Рисую " + color + " круг с радиусом " + radius);
    }
}
