/**
 * Практика 3, Часть 1, Задание 1.1: Классификация числа.
 * Метод classify(int): "отрицательное" | "ноль" | "однозначное" | "двузначное" | "трёхзначное" | "большое".
 * @see <a href="https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3">Практика 3</a>
 */
package part1.task1_1;

public class NumberClassifier {

    /**
     * Классифицирует число по диапазону. Порядок проверок важен:
     * сначала особые случаи (отрицательное, ноль), затем по величине.
     * @param number целое число
     * @return одна из строк: "отрицательное", "ноль", "однозначное", "двузначное", "трёхзначное", "большое"
     */
    public static String classify(int number) {
        if (number < 0) return "отрицательное";
        if (number == 0) return "ноль";
        if (number >= 1000) return "большое";
        if (number >= 100) return "трёхзначное";
        if (number >= 10) return "двузначное";
        return "однозначное";
    }

    /**
     * Задание для студента: классификация с учётом чётности.
     * Для number <= 0 верните результат classify(number) без изменений.
     * Для положительных добавьте к результату classify(number) подпись чётности:
     *   " чётное" если number % 2 == 0, иначе " нечётное".
     * Подсказка: используйте тернарный оператор или if/else; сначала получите base = classify(number).
     */
    public static String classifyWithParity(int number) {
        String base = classify(number);
        if (number <= 0) return base;
        // СТУДЕНТ: верните base + " чётное" или base + " нечётное" в зависимости от number % 2 (тернарный оператор ? :)
        return base;
    }

    public static void main(String[] args) {
        int[] test = { -5, 0, 7, 42, 100, 1000, -999 };
        System.out.println("--- classify ---");
        for (int n : test) {
            System.out.println(n + " -> " + classify(n));
        }
        System.out.println("\n--- classifyWithParity (дополните метод выше и проверьте вывод) ---");
        for (int n : test) {
            System.out.println(n + " -> " + classifyWithParity(n));
        }
    }
}
