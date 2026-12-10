package com.mybank.domain;

/** Клієнт банку, якому належить рахунок. */
public class Customer {
    private final String firstName;
    private final String lastName;
    private Account account;

    public Customer(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Account getAccount() { return account; }
    public void setAccount(Account account) { this.account = account; }
}
