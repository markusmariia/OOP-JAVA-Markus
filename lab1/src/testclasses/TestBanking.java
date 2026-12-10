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
        Account account = new Account(500);
        System.out.printf("Початковий баланс: %.2f%n", account.getBalance());
        check(account.withdraw(150), "Зняття 150");
        check(account.deposit(22.50), "Поповнення 22.50");
        check(account.withdraw(47.62), "Зняття 47.62");
        check(!account.withdraw(400), "Недостатньо коштів");
        check(!account.deposit(-10), "Від'ємне поповнення");
        check(!account.withdraw(0), "Нульове зняття");
        check(equal(account.getBalance(), 324.88), "Підсумковий баланс");
        System.out.printf("Кінцевий баланс: %.2f%n", account.getBalance());
        System.out.println("Усі перевірки пройдено.");
    }
}
