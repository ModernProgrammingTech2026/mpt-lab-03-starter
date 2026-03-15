/**
 * Практика 3, Часть 3, Задание 3.1: Truck extends Vehicle.
 */
package part3.task3_1;

public class Truck extends Vehicle {
    private final double cargoCapacityTons;

    public Truck(String brand, String model, int year, double fuelLevel, double cargoCapacityTons) {
        super(brand, model, year, fuelLevel);
        this.cargoCapacityTons = cargoCapacityTons;
    }

    @Override
    public double getFuelConsumption() {
        return 20 + cargoCapacityTons * 3;
    }

    @Override
    public String getType() {
        return "Truck";
    }
}
