/**
 * Практика 3, Часть 3, Задание 3.2: Банковский счёт с инкапсуляцией.
 * PIN не экспонируется наружу; при трёх неверных попытках счёт блокируется.
 * @see <a href="https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3">Практика 3</a>
 */
package part3.task3_2;

public class BankAccount {
    private final String accountNumber;
    private double balance;
    private final String owner;
    private int failedAttempts;  // счётчик неверных вводов PIN при withdraw
    private boolean blocked;
    private String pin;  // скрыт: нет getter/setter — инкапсуляция

    public BankAccount(String accountNumber, String owner, String pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.pin = pin;
        this.balance = initialBalance >= 0 ? initialBalance : 0;
        this.failedAttempts = 0;
        this.blocked = false;
    }

    /**
     * Снятие средств. Порядок: проверка блокировки → проверка PIN → проверка суммы → списание.
     * При неверном PIN увеличивается счётчик попыток; при 3 попытках счёт блокируется.
     */
    public boolean withdraw(String enteredPin, double amount) {
        if (blocked) {
            System.out.println("Счёт заблокирован.");
            return false;
        }
        if (!validatePin(enteredPin)) {
            failedAttempts++;
            if (failedAttempts >= 3) {
                blocked = true;
                System.out.println("Счёт заблокирован после 3 неверных попыток.");
            }
            return false;
        }
        failedAttempts = 0;  // верный PIN — сброс счётчика
        if (amount <= 0 || amount > balance) {
            System.out.println("Недопустимая сумма или недостаточно средств.");
            return false;
        }
        balance -= amount;
        return true;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Сумма должна быть положительной.");
            return;
        }
        balance += amount;
    }

    /** Проверка PIN без раскрытия значения pin (сравнение через equals). */
    public boolean validatePin(String enteredPin) {
        return pin != null && pin.equals(enteredPin);
    }

    /** Маскировка баланса при большом значении (инкапсуляция данных). */
    public String getMaskedBalance() {
        if (balance > 100_000) return "******";
        return String.format("%.2f", balance);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwner() { return owner; }
    public boolean isBlocked() { return blocked; }

    @Override
    public String toString() {
        String prefix = blocked ? "[ЗАБЛОКИРОВАН] " : "";
        return prefix + accountNumber + " " + owner + " баланс: " + getMaskedBalance();
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount("ACC-001", "Иванов", "1234", 50_000);
        System.out.println(acc);
        acc.withdraw("0000", 100);
        acc.withdraw("0000", 100);
        acc.withdraw("0000", 100);
        System.out.println(acc);
        BankAccount acc2 = new BankAccount("ACC-002", "Петров", "5678", 150_000);
        System.out.println(acc2);
        acc2.withdraw("5678", 10_000);
        System.out.println(acc2);
    }
}
