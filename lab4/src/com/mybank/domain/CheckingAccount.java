package com.mybank.domain;

public class CheckingAccount extends Account {
    private final double overdraftAmount;

    public CheckingAccount(double balance) { this(balance, 0); }

    public CheckingAccount(double balance, double overdraftAmount) {
        super(balance);
        if (!Double.isFinite(overdraftAmount) || overdraftAmount < 0) {
            throw new IllegalArgumentException("Некоректний ліміт овердрафту");
        }
        this.overdraftAmount = overdraftAmount;
    }

    @Override
    public boolean withdraw(double amount) {
        if (!validAmount(amount) || amount - balance > overdraftAmount) return false;
        balance -= amount;
        return true;
    }
}
