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
        Bank bank = new Bank();
        bank.addCustomer("Іван", "Петренко");
        bank.addCustomer("Олена", "Коваль");
        bank.addCustomer("Андрій", "Шевченко");
        bank.addCustomer("Марія", "Бондар");
        double[] balances = {500, 300, 1500, 100};
        check(bank.getNumberOfCustomers() == 4, "Кількість клієнтів");
        for (int i = 0; i < bank.getNumberOfCustomers(); i++) {
            Customer customer = bank.getCustomer(i);
            customer.setAccount(new Account(balances[i]));
            System.out.printf("%d. %s %s — %.2f%n", i + 1,
                customer.getFirstName(), customer.getLastName(), customer.getAccount().getBalance());
        }
        check(bank.getCustomer(1).getAccount().deposit(50), "Поповнення другого клієнта");
        check(equal(bank.getCustomer(1).getAccount().getBalance(), 350), "Перевірка балансу");
        check(equal(bank.getCustomer(0).getAccount().getBalance(), 500), "Незалежність рахунків");
        try {
            bank.getCustomer(4);
            throw new AssertionError("Перевірка індексу");
        } catch (IndexOutOfBoundsException expected) { /* Очікувана ситуація. */ }
        System.out.println("Кількість клієнтів: " + bank.getNumberOfCustomers());
        System.out.println("Усі перевірки пройдено.");
    }
}
