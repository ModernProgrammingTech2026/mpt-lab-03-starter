/**
 * Практика 3, Часть 3, Задание 3.1: Легковой автомобиль — конкретная реализация Vehicle.
 * Расход зависит от типа КПП (автомат/механика).
 */
package part3.task3_1;

public class Car extends Vehicle {
    private final int doors;
    private final boolean automatic;

    public Car(String brand, String model, int year, double fuelLevel, int doors, boolean automatic) {
        super(brand, model, year, fuelLevel);
        this.doors = doors;
        this.automatic = automatic;
    }

    @Override
    public double getFuelConsumption() {
        return automatic ? 9.5 : 8.0;  // л/100 км
    }

    @Override
    public String getType() {
        return "Car";
    }

    public void honk() {
        System.out.println("Би-би!");
    }
}
