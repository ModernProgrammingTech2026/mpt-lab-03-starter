/**
 * Практика 3, Часть 2, Задание 2.3: Работа со строками в цикле.
 * @see <a href="https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3">Практика 3</a>
 */
package part2.task2_3;

public class StringProcessor {

    private static final String VOWELS = "aeiouAEIOUаеёиоуыэюяАЕЁИОУЫЭЮЯ";

    public static int countVowels(String text) {
        if (text == null) return 0;
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (VOWELS.indexOf(text.charAt(i)) >= 0) count++;
        }
        return count;
    }

    public static boolean isPalindrome(String text) {
        if (text == null) return false;
        String normalized = text.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase();
        int left = 0, right = normalized.length() - 1;
        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    public static String reverse(String text) {
        if (text == null) return null;
        char[] arr = text.toCharArray();
        int l = 0, r = arr.length - 1;
        while (l < r) {
            char t = arr[l];
            arr[l] = arr[r];
            arr[r] = t;
            l++;
            r--;
        }
        return new String(arr);
    }

    public static String findLongestWord(String sentence) {
        if (sentence == null || sentence.isBlank()) return "";
        String[] words = sentence.trim().split("\\s+");
        String longest = "";
        for (String w : words) {
            String clean = w.replaceAll("[^\\p{L}\\p{N}-]", "");
            if (clean.length() > longest.length()) longest = clean;
        }
        return longest;
    }

    /**
     * Задание для студента: подсчёт слов в строке.
     * Подсказки: если sentence == null или после trim() пустая — вернуть 0.
     * Иначе: sentence.trim().split("\\s+") даёт массив слов; длина массива — количество слов.
     * Учтите: для пустой строки split("\\s+") может вернуть массив с одним пустым элементом — проверьте isBlank() в начале.
     * Ожидаемый результат для "The quick brown fox jumps over the lazy dog" — 9 слов.
     */
    public static int countWords(String sentence) {
        if (sentence == null || sentence.isBlank()) return 0;
        // СТУДЕНТ: разбейте строку по пробелам (trim(), split("\\s+")), верните длину массива как количество слов
        return 0; // замените: String[] words = sentence.trim().split("\\s+"); return words.length;
    }

    public static void main(String[] args) {
        String[] texts = {
            "Привет, Java-разработчик!",
            "топот", "Madam", "hello",
            "А роза упала на лапу Азора",
            "The quick brown fox jumps over the lazy dog"
        };
        for (String t : texts) {
            System.out.println("Текст: " + t);
            System.out.println("  Гласных: " + countVowels(t) + ", палиндром: " + isPalindrome(t));
            System.out.println("  Реверс: " + reverse(t));
            System.out.println("  Слов: " + countWords(t) + ", самое длинное слово: " + findLongestWord(t));
        }
    }
}
