/**
 * Практика 3, Часть 4, Задание 4.1: Система скидок (перегрузка методов).
 * @see <a href="https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3">Практика 3</a>
 */
package part4.task4_1;

public class DiscountCalculator {

    /** Скидка по типу клиента (VIP, regular, new). Overloading: та же имя, другой набор параметров. */
    public static double calculateDiscount(double price, String customerType) {
        return switch (customerType.toLowerCase()) {
            case "vip" -> price * 0.30;
            case "regular" -> price * 0.10;
            case "new" -> price * 0.05;
            default -> 0;
        };
    }

    /** Скидка по количеству покупок (10+, 50+, 100+). */
    public static double calculateDiscount(double price, int purchaseCount) {
        if (purchaseCount >= 100) return price * 0.20;
        if (purchaseCount >= 50) return price * 0.15;
        if (purchaseCount >= 10) return price * 0.10;
        return 0;
    }

    /** Скидка по промокоду и флагу первого заказа; итог ограничен 50% от цены. */
    public static double calculateDiscount(double price, String promoCode, boolean isFirstOrder) {
        double discount = 0;
        if ("SAVE10".equals(promoCode)) discount = price * 0.10;
        if ("SAVE20".equals(promoCode)) discount = price * 0.20;
        if (isFirstOrder) discount += price * 0.05;
        return Math.min(discount, price * 0.50);
    }

    /**
     * Задание для студента: 4-я перегрузка — скидка по возрасту (сигнатура double, int, boolean — не конфликтует с (double, int) по количеству покупок).
     * Если useAgeRule == false, верните 0. Иначе: возраст < 18 → 5% от цены, 18–65 → 0%, 65+ → 10%.
     * Ожидаемый результат для price=10000, age=70, true: скидка 1000.0 руб.
     */
    public static double calculateDiscount(double price, int age, boolean useAgeRule) {
        if (!useAgeRule) return 0;
        // СТУДЕНТ: реализуйте правило по возрасту (age < 18 → 5%, 18–65 → 0, 65+ → 10%). Верните сумму скидки.
        return 0;
    }

    public static void main(String[] args) {
        double price = 10000.0;
        System.out.println("Скидка VIP: " + calculateDiscount(price, "vip") + " руб.");
        System.out.println("Скидка за 75 покупок: " + calculateDiscount(price, 75) + " руб.");
        System.out.println("Скидка SAVE20 + первый заказ: " + calculateDiscount(price, "SAVE20", true) + " руб.");
        System.out.println("Скидка по возрасту (70 лет): " + calculateDiscount(price, 70, true) + " руб.");
    }
}
