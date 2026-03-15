/**
 * Практика 3, Часть 5, Задание 5.1: Herbivore.
 */
package part5.task5_1;

public abstract class Herbivore extends Animal {

    public Herbivore(String name, int age, double weight) {
        super(name, age, weight);
    }

    public void graze() {
        energyLevel = Math.min(100, energyLevel + 15);
    }
}
