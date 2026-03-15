/**
 * Практика 3, Часть 5, Задание 5.1: Интерфейс Trainable.
 */
package part5.task5_1;

import java.util.List;

public interface Trainable {
    void train(String command);
    List<String> listCommands();
}
