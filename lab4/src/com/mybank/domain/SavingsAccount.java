package com.mybank.domain;

public class SavingsAccount extends Account {
    private final double interestRate;

    public SavingsAccount(double balance, double interestRate) {
        super(balance);
        if (!Double.isFinite(interestRate) || interestRate < 0) {
            throw new IllegalArgumentException("Некоректна ставка");
        }
        this.interestRate = interestRate;
    }

    public void accumulateInterest() { deposit(balance * interestRate); }

    @Override
    public boolean withdraw(double amount) {
        if (!validAmount(amount) || amount > balance) return false;
        balance -= amount;
        return true;
    }
}
