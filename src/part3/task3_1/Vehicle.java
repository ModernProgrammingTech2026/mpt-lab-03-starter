/**
 * Практика 3, Часть 3, Задание 3.1: Абстрактный базовый класс для транспорта.
 * Хранит общее состояние (марка, модель, год, уровень топлива) и шаблонные методы.
 * Подклассы реализуют {@link #getFuelConsumption()} и {@link #getType()}.
 */
package part3.task3_1;

public abstract class Vehicle {
    private final String brand;
    private final String model;
    private final int year;
    private double fuelLevel;  // 0.0 .. 1.0 (доля заполнения бака)

    public Vehicle(String brand, String model, int year, double fuelLevel) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        setFuelLevel(fuelLevel);
    }

    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getFuelLevel() { return fuelLevel; }

    public void setFuelLevel(double level) {
        if (level < 0 || level > 1.0)
            throw new IllegalArgumentException("fuelLevel должен быть от 0.0 до 1.0");
        this.fuelLevel = level;
    }

    /** Расход топлива в литрах на 100 км. Реализуется в подклассах. */
    public abstract double getFuelConsumption();
    /** Тип ТС (например "Car", "Truck"). Реализуется в подклассах. */
    public abstract String getType();

    /** Расчёт потребного топлива на заданную дистанцию (л). Использует полиморфный getFuelConsumption(). */
    public double calculateFuelNeeded(double distanceKm) {
        return distanceKm * getFuelConsumption() / 100.0;
    }

    /** Проверка, хватит ли топлива в баке заданной ёмкости на дистанцию. */
    public boolean canTravel(double distanceKm, double tankCapacityLiters) {
        return calculateFuelNeeded(distanceKm) <= tankCapacityLiters;
    }

    @Override
    public String toString() {
        return getType() + " " + brand + " " + model + " (" + year + "), fuelLevel=" + fuelLevel;
    }
}
