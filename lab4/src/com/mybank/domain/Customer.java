package com.mybank.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Клієнт може мати декілька рахунків різних типів. */
public class Customer {
    private final String firstName;
    private final String lastName;
    private final List<Account> accounts = new ArrayList<>();

    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public void addAccount(Account account) { accounts.add(Objects.requireNonNull(account)); }
    public Account getAccount(int index) { return accounts.get(index); }
    public int getNumberOfAccounts() { return accounts.size(); }
}
