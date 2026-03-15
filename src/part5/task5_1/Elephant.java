/**
 * Практика 3, Часть 5, Задание 5.1: Elephant extends Herbivore.
 */
package part5.task5_1;

public class Elephant extends Herbivore {

    public Elephant(String name, int age, double weight) {
        super(name, age, weight);
    }

    @Override
    public String makeSound() {
        return "Тууут!";
    }

    public void trumpet() {
        System.out.println("Тууут!");
    }
}
