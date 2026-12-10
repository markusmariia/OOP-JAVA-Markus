package testclasses;

import com.mybank.domain.*;
import java.util.Locale;

/** Демонстрація роботи класів та автоматична перевірка результатів. */
public class TestBanking {
    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
    }

    private static boolean equal(double actual, double expected) {
        return Math.abs(actual - expected) < 0.000001;
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Customer customer = new Customer("Іван", "Петренко");
        Account account = new Account(500);
        customer.setAccount(account);
        check(customer.getAccount() == account, "Зв'язок об'єктів");
        check(customer.getAccount().deposit(100), "Поповнення");
        check(customer.getAccount().withdraw(50), "Зняття");
        check(!customer.getAccount().withdraw(1000), "Недостатньо коштів");
        check(equal(account.getBalance(), 550), "Спільне посилання на рахунок");
        System.out.printf("Клієнт: %s %s%n", customer.getFirstName(), customer.getLastName());
        System.out.printf("Баланс: %.2f%n", customer.getAccount().getBalance());
        System.out.println("Усі перевірки пройдено.");
    }
}
