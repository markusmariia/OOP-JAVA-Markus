package com.mybank.domain;

/** Банківський рахунок з інкапсульованим балансом. */
public class Account {
    private double balance;

    public Account(double balance) {
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Некоректний початковий баланс");
        }
        this.balance = balance;
    }

    public double getBalance() { return balance; }

    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || !Double.isFinite(balance + amount)) return false;
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }
}
