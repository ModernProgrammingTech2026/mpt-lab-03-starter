/**
 * Практика 3, Часть 5, Задание 5.1: Predator.
 */
package part5.task5_1;

public abstract class Predator extends Animal {

    public Predator(String name, int age, double weight) {
        super(name, age, weight);
    }

    public void hunt() {
        energyLevel = Math.min(100, energyLevel + 30);
        weight = Math.max(0, weight - 0.5);
    }
}
