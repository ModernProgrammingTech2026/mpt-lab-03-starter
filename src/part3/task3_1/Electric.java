/**
 * Практика 3, Часть 3, Задание 3.1: Интерфейс Electric.
 */
package part3.task3_1;

public interface Electric {
    double getBatteryLevel();
    double getRangeKm();
    void charge(double hours);
}
