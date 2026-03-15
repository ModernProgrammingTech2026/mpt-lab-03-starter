/**
 * Практика 3, Часть 5, Задание 5.1: Демонстрация системы зоопарка.
 */
package part5.task5_1;

public class ZooDemo {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();
        Lion lion = new Lion("Симба", 5, 180);
        lion.train("сидеть");
        zoo.addAnimal(lion);
        zoo.addAnimal(new Elephant("Дамбо", 10, 5000));

        System.out.println("=== Шум ===");
        zoo.makeNoise();

        System.out.println("\n=== Кормление ===");
        zoo.feedAll();

        System.out.println("\n=== Животные с энергией >= 40 (дополните getAnimalsWithEnergyAbove в Zoo и проверьте) ===");
        zoo.getAnimalsWithEnergyAbove(40).forEach(a -> System.out.println(a.getName() + " energy=" + a.getEnergyLevel()));

        System.out.println("\n=== Голодные (energy < 30) ===");
        zoo.getHungryAnimals().forEach(a -> System.out.println(a.getName() + " energy=" + a.getEnergyLevel()));

        System.out.println("\n=== Поиск по имени ===");
        zoo.findAnimal("Симба").ifPresent(a -> System.out.println("Найден: " + a.getName()));
        zoo.findAnimal("Нет такого").ifPresentOrElse(a -> {}, () -> System.out.println("Не найден"));

        System.out.println("Команды льва: " + lion.listCommands());
    }
}
