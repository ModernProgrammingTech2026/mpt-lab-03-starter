/**
 * Практика 3, Часть 2, Задание 2.2: Числа Фибоначчи.
 * @see <a href="https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3">Практика 3</a>
 */
package part2.task2_2;

public class Fibonacci {

    /** Итеративный расчёт F(n): храним два последних значения, следующее = a + b. */
    public static long fibIterative(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        long a = 0, b = 1;
        int k = 2;
        while (k <= n) {
            long next = a + b;
            a = b;
            b = next;
            k++;
        }
        return b;
    }

    /** То же через for: F(0)=0, F(1)=1, далее F(k)=F(k-1)+F(k-2). */
    public static long fibFor(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        long a = 0, b = 1;
        for (int k = 2; k <= n; k++) {
            long next = a + b;
            a = b;
            b = next;
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println("F(0)..F(15):");
        for (int i = 0; i <= 15; i++) {
            System.out.println("F(" + i + ") = " + fibFor(i));
        }
        int n = 0;
        while (fibFor(n) <= 1000) n++;
        System.out.println("Первое число Фибоначчи > 1000: F(" + n + ") = " + fibFor(n));
    }
}
