package com.mybank.domain;

/** Базовий рахунок; спільна логіка для різних типів рахунків. */
public abstract class Account {
    protected double balance;

    protected Account(double balance) {
        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Некоректний початковий баланс");
        }
        this.balance = balance;
    }

    public double getBalance() { return balance; }

    public boolean deposit(double amount) {
        if (!validAmount(amount) || !Double.isFinite(balance + amount)) return false;
        balance += amount;
        return true;
    }

    protected boolean validAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    public abstract boolean withdraw(double amount);
}
