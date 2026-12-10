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
        Customer customer = bank.getCustomer(0);
        SavingsAccount savings = new SavingsAccount(500, 0.05);
        CheckingAccount checking = new CheckingAccount(200, 100);
        customer.addAccount(savings);
        customer.addAccount(checking);
        check(customer.getNumberOfAccounts() == 2, "Два рахунки");
        savings.accumulateInterest();
        check(equal(savings.getBalance(), 525), "Нарахування 5% відсотків");
        check(!savings.withdraw(600), "Ощадний рахунок без овердрафту");
        check(checking.withdraw(250), "Зняття з овердрафтом");
        check(equal(checking.getBalance(), -50), "Від'ємний баланс");
        check(!checking.withdraw(51), "Перевищення ліміту");
        check(checking.withdraw(50), "Точна межа овердрафту");
        check(!checking.withdraw(1), "Вичерпаний овердрафт");
        check(checking.deposit(200), "Погашення овердрафту");
        // Поліморфізм: робота з обома типами через спільний тип Account.
        for (int i = 0; i < customer.getNumberOfAccounts(); i++) {
            Account account = customer.getAccount(i);
            check(account.withdraw(20), "Поліморфний виклик withdraw");
            System.out.printf("%s: %.2f%n", account.getClass().getSimpleName(), account.getBalance());
        }
        check(equal(savings.getBalance(), 505), "Ощадний баланс");
        check(equal(checking.getBalance(), 80), "Поточний баланс");
        System.out.println("Усі перевірки пройдено.");
    }
}
