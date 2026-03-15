/**
 * Практика 3, Часть 2, Задание 2.4: break, continue и метки (labels).
 * Демонстрирует: continue (пропуск итерации), continue outer (переход к следующей итерации внешнего цикла),
 * break search (выход из вложенных циклов по метке).
 * @see <a href="https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3">Практика 3</a>
 */
package part2.task2_4;

public class LoopControl {
    public static void main(String[] args) {
        // --- Блок 1: первое простое число > 100 с меткой outer ---
        System.out.println("--- Первое простое > 100 ---");
        int n = 101;
        outer:  // метка для внешнего цикла: continue outer перейдёт сюда на следующую итерацию
        while (true) {
            // чётные (кроме 2) не простые — переходим к следующему n
            if (n % 2 == 0 && n != 2) {
                n++;
                continue;
            }
            // проверка делителей от 3 до sqrt(n)
            for (int d = 3; d * d <= n; d += 2) {
                if (n % d == 0) {
                    n++;
                    continue outer;  // n составное — выходим из for и переходим к следующей итерации while
                }
            }
            break;  // делителей нет — n простое, выходим из while
        }
        System.out.println("Первое простое > 100: " + n);

        System.out.println("\n--- Нечётные, не кратные 3 (от 1 до 20) ---");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) continue;
            if (i % 3 == 0) continue;
            System.out.print(i + " ");
        }
        System.out.println();

        // --- Блок 3: поиск в матрице — break search выходит из обоих циклов ---
        System.out.println("\n--- Поиск в матрице ---");
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int target = 5;
        int foundRow = -1, foundCol = -1;
        search:  // метка для вложенных циклов: break search выходит из for (row) и for (col)
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == target) {
                    foundRow = row;
                    foundCol = col;
                    break search;  // выход из обоих циклов сразу
                }
            }
        }
        if (foundRow != -1) {
            System.out.printf("Число %d найдено на позиции [%d][%d]%n", target, foundRow, foundCol);
        }
    }
}
