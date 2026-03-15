/**
 * Практика 3, Часть 5, Задание 5.1: Lion extends Predator implements Trainable.
 */
package part5.task5_1;

import java.util.ArrayList;
import java.util.List;

public class Lion extends Predator implements Trainable {
    private final List<String> commands = new ArrayList<>();

    public Lion(String name, int age, double weight) {
        super(name, age, weight);
    }

    @Override
    public String makeSound() {
        return "Р-р-р!";
    }

    public void roar() {
        System.out.println("Р-р-р!");
    }

    @Override
    public void train(String command) {
        commands.add(command);
    }

    @Override
    public List<String> listCommands() {
        return new ArrayList<>(commands);
    }
}
