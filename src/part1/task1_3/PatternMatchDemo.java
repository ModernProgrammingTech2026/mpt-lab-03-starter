/**
 * Практика 3, Часть 1, Задание 1.3: switch с паттерн-матчингом (Java 17+).
 * describe(Object): null, Integer, String, Double, int[], default.
 * @see <a href="https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3">Практика 3</a>
 */
package part1.task1_3;

public class PatternMatchDemo {

    public static String describe(Object obj) {
        return switch (obj) {
            case null -> "null";
            case Integer i when i > 0 -> "Integer (положительное): " + i;
            case Integer i -> "Integer (не положительное): " + i;
            case String s when s.isEmpty() -> "String (пустая)";
            case String s -> "String (непустая): " + s;
            case Double d -> "Double: " + d;
            case int[] arr -> "int[] длина=" + arr.length;
            default -> "Другой объект: " + obj.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(null));
        System.out.println(describe(42));
        System.out.println(describe(-5));
        System.out.println(describe(""));
        System.out.println(describe("Привет"));
        System.out.println(describe(3.14));
        System.out.println(describe(new int[]{1, 2, 3}));
        System.out.println(describe(true));
    }
}
