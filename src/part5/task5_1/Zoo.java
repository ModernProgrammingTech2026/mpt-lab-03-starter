/**
 * Практика 3, Часть 5, Задание 5.1: Зоопарк — хранит список Animal и вызывает полиморфные методы
 * (eat, makeSound). Работает с любыми подклассами Animal (Lion, Elephant и т.д.).
 */
package part5.task5_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Zoo {
    private final List<Animal> animals = new ArrayList<>();

    public void addAnimal(Animal a) {
        animals.add(a);
    }

    /** Кормит всех животных (вызов полиморфного eat). */
    public void feedAll() {
        for (Animal a : animals) {
            a.eat(50);
        }
    }

    /** Выводит имя и звук каждого животного (makeSound — динамическая диспетчеризация). */
    public void makeNoise() {
        for (Animal a : animals) {
            System.out.println(a.getName() + ": " + a.makeSound());
        }
    }

    /** Возвращает список животных с уровнем энергии ниже 30. */
    public List<Animal> getHungryAnimals() {
        List<Animal> hungry = new ArrayList<>();
        for (Animal a : animals) {
            if (a.getEnergyLevel() < 30) hungry.add(a);
        }
        return hungry;
    }

    /** Поиск животного по имени. */
    public Optional<Animal> findAnimal(String name) {
        for (Animal a : animals) {
            if (name.equals(a.getName())) return Optional.of(a);
        }
        return Optional.empty();
    }

    /**
     * Задание для студента: вернуть список животных с уровнем энергии не ниже threshold.
     * Подсказка: по аналогии с getHungryAnimals создайте новый ArrayList, переберите animals,
     * добавляйте a в список только если a.getEnergyLevel() >= threshold. Ожидание: после feedAll()
     * оба животного (Симба, Дамбо) должны попасть в список при threshold=40.
     */
    public List<Animal> getAnimalsWithEnergyAbove(int threshold) {
        List<Animal> result = new ArrayList<>();
        for (Animal a : animals) {
            // СТУДЕНТ: добавьте условие if (a.getEnergyLevel() >= threshold) result.add(a);
        }
        return result;
    }
}
