/**
 * Практика 3, Часть 5, Задание 5.1: Абстрактный базовый класс животного.
 * Общее состояние: имя, возраст, вес, уровень энергии. Подклассы реализуют makeSound().
 */
package part5.task5_1;

public abstract class Animal {
    protected String name;
    protected int age;
    protected double weight;
    protected int energyLevel;  // 0..100

    public Animal(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.energyLevel = 50;
    }

    public void eat(int calories) {
        energyLevel = Math.min(100, energyLevel + calories / 10);
    }

    public void sleep(int hours) {
        energyLevel = Math.min(100, energyLevel + hours * 5);
    }

    /** Звук, издаваемый животным. Реализуется в подклассах (полиморфизм). */
    public abstract String makeSound();

    public String getName() { return name; }
    public int getEnergyLevel() { return energyLevel; }
}
