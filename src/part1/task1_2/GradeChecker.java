/**
 * Практика 3, Часть 1, Задание 1.2: Оценка успеваемости.
 * Два варианта getGrade(int): классический switch и стрелочный (Java 14+).
 * @see <a href="https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3">Практика 3</a>
 */
package part1.task1_2;

public class GradeChecker {

    /** Классический switch: case 10 и 9 объединены через fall-through (без break). */
    public static String getGradeClassic(int score) {
        switch (score / 10) {
            case 10:
            case 9:
                return "Отлично (A)";
            case 8:
                return "Хорошо (B)";
            case 7:
                return "Удовлетворительно (C)";
            case 6:
                return "Слабо (D)";
            default:
                return "Неудовлетворительно (F)";
        }
    }

    /** Стрелочный switch (Java 14+): выражение, case 10, 9 в одной ветке. */
    public static String getGradeArrow(int score) {
        return switch (score / 10) {
            case 10, 9 -> "Отлично (A)";
            case 8 -> "Хорошо (B)";
            case 7 -> "Удовлетворительно (C)";
            case 6 -> "Слабо (D)";
            default -> "Неудовлетворительно (F)";
        };
    }

    public static void main(String[] args) {
        int[] test = { 95, 85, 73, 62, 45, 100, 0 };
        System.out.println("Классический switch:");
        for (int s : test) {
            System.out.println(s + " -> " + getGradeClassic(s));
        }
        System.out.println("\nСтрелочный switch:");
        for (int s : test) {
            System.out.println(s + " -> " + getGradeArrow(s));
        }
    }
}
