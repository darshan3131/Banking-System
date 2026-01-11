package com.example.banking;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Account {

    private String id;
    private String name;
    private double balance;
    private List<Transaction> transactionHistory;

    public Account(String id, String name, double initialBalance) {
        this.id = id;
        this.name = name;
        this.balance = initialBalance;
        // Very important: initialize the list!
        this.transactionHistory = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public void setName(String name) {
        this.name = name;
    }


    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Deposit amount must be positive!");
            return;
        }

        balance += amount;

        // record the transaction
        Transaction tx = new Transaction(
                "DEPOSIT",
                amount,
                balance,
                "Deposit of " + amount
        );
        transactionHistory.add(tx);

        System.out.println("Deposit successful. New balance: " + balance);
    }

    /**
     * Removes money from the account
     * @param amount must be positive and ≤ current balance
     */
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive!");
            return;
        }

        if (amount > balance) {
            System.out.println("Error: Insufficient funds! Available: " + balance);
            return;
        }

        balance -= amount;

        // Record the transaction
        Transaction tx = new Transaction(
                "WITHDRAWAL",
                amount,
                balance,
                "Withdrawal of " + amount
        );
        transactionHistory.add(tx);

        System.out.println("Withdrawal successful. New balance: " + balance);
    }

    /**
     * Transfers money to another account
     * @param amount money to send
     * @param target the receiving account
     */
    public void transfer(double amount, Account target) {
        if (target == null) {
            System.out.println("Error: Target account does not exist!");
            return;
        }

        if (amount <= 0) {
            System.out.println("Error: Transfer amount must be positive!");
            return;
        }

        if (amount > balance) {
            System.out.println("Error: Insufficient funds for transfer!");
            return;
        }

        // 1. Take money from this account
        this.withdraw(amount);

        // 2. Give money to target account
        target.deposit(amount);

        System.out.println("Transfer successful: " + amount +
                " from " + id + " to " + target.getId());
    }

    /**
     * Shows basic account information
     * Useful for debugging and menu display
     */
    public void printInfo() {
        System.out.println("Account ID:     " + id);
        System.out.println("Name:           " + name);
        System.out.println("Balance:        " + balance);
        System.out.println("Transactions:   " + transactionHistory.size());
    }
}