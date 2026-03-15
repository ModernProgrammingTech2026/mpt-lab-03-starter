/**
 * Практика 3, Часть 2, Задание 2.1: Таблица умножения 1–10.
 * @see <a href="https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3">Практика 3</a>
 */
package part2.task2_1;

public class MultiplicationTable {

    public static void main(String[] args) {
        // Внешний цикл — строка (множитель i), внутренний — столбец (j); ячейка = i * j
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%4d", i);
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }
}
