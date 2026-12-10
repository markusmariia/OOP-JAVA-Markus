package com.mybank.domain;

/** Банк з масивом клієнтів. */
public class Bank {
    private final Customer[] customers = new Customer[10];
    private int numberOfCustomers;

    public void addCustomer(String firstName, String lastName) {
        if (numberOfCustomers == customers.length) {
            throw new IllegalStateException("Масив клієнтів заповнено");
        }
        customers[numberOfCustomers++] = new Customer(firstName, lastName);
    }

    public int getNumberOfCustomers() { return numberOfCustomers; }

    public Customer getCustomer(int index) {
        if (index < 0 || index >= numberOfCustomers) {
            throw new IndexOutOfBoundsException("Немає клієнта з таким індексом");
        }
        return customers[index];
    }
}
