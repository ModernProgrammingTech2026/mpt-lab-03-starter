/**
 * Практика 3, Часть 4, Задание 4.2: Абстрактный базовый класс фигуры.
 * Подклассы реализуют area(), perimeter(), draw(). compareArea использует полиморфные вызовы area().
 */
package part4.task4_2;

public abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    public abstract double area();
    public abstract double perimeter();
    public abstract void draw();

    /** Сравнение площадей двух фигур (вызов area() — динамическая диспетчеризация). */
    public int compareArea(Shape other) {
        return Double.compare(this.area(), other.area());
    }

    @Override
    public String toString() {
        return String.format("%s[цвет=%s, S=%.2f, P=%.2f]",
            getClass().getSimpleName(), color, area(), perimeter());
    }
}
