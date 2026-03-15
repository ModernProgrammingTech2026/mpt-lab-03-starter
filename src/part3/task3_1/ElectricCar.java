/**
 * Практика 3, Часть 3, Задание 3.1: Электромобиль — наследует Car и реализует интерфейс Electric.
 * fuelLevel в базовом Vehicle не используется (передаётся 0); запас хода задаётся батареей.
 */
package part3.task3_1;

public class ElectricCar extends Car implements Electric {
    private double batteryLevel;   // 0.0 .. 1.0
    private final double maxRangeKm;

    public ElectricCar(String brand, String model, int year, double batteryLevel, double maxRangeKm, int doors, boolean automatic) {
        super(brand, model, year, 0, doors, automatic);  // fuelLevel=0, т.к. топлива нет
        this.batteryLevel = Math.max(0, Math.min(1, batteryLevel));
        this.maxRangeKm = maxRangeKm;
    }

    @Override
    public double getFuelConsumption() {
        return 0;  // расход топлива отсутствует
    }

    @Override
    public String getType() {
        return "ElectricCar";
    }

    @Override
    public double getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public double getRangeKm() {
        return batteryLevel * maxRangeKm;
    }

    @Override
    public void charge(double hours) {
        batteryLevel = Math.min(1.0, batteryLevel + 0.20 * hours);
    }
}
