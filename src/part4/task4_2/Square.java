/**
 * Практика 3, Часть 4, Задание 4.2: Square extends Rectangle.
 */
package part4.task4_2;

public class Square extends Rectangle {

    public Square(String color, double side) {
        super(color, side, side);
    }

    @Override
    public void draw() {
        System.out.println("Рисую " + color + " квадрат со стороной " + width);
    }
}
