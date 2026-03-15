/**
 * Практика 3, Часть 3, Задание 3.1: Демонстрация полиморфизма — список Vehicle,
 * вызов calculateFuelNeeded (динамическая диспетчеризация) и сужение типа (instanceof) для ElectricCar/Car.
 */
package part3.task3_1;

import java.util.ArrayList;
import java.util.List;

public class FleetDemo {
    public static void main(String[] args) {
        List<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Car("Toyota", "Camry", 2022, 0.8, 4, true));
        fleet.add(new Car("Lada", "Vesta", 2023, 0.5, 4, false));
        fleet.add(new Truck("Kamaz", "грузовик", 2020, 0.6, 10));
        fleet.add(new ElectricCar("Tesla", "Model 3", 2024, 0.7, 500, 4, true));

        double distanceKm = 500;
        for (Vehicle v : fleet) {
            System.out.println(v);
            System.out.println("  Расход на " + distanceKm + " км: " + v.calculateFuelNeeded(distanceKm) + " л");
            // Сужение типа: доступ к методам интерфейса Electric только у ElectricCar
            if (v instanceof ElectricCar ec) {
                System.out.println("  Запас хода: " + ec.getRangeKm() + " км");
            }
            if (v instanceof Car c) {
                c.honk();
            }
        }
    }
}
