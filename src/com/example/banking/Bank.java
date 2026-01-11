package com.example.banking;

import java.util.ArrayList;
import java.util.List;

/**
 * Central class that manages ALL accounts in the bank
 * Like a real bank's database, but in memory (List)
 */
public class Bank {

    // All accounts are stored here
    private List<Account> accounts;

    public Bank() {
        this.accounts = new ArrayList<>();
    }

    /**
     * Add a new account to the bank
     */
    public void addAccount(Account account) {
        if (account == null) {
            System.out.println("Error: Cannot add null account!");
            return;
        }

        // Simple check - avoid duplicate IDs (very basic version)
        for (Account acc : accounts) {
            if (acc.getId().equals(account.getId())) {
                System.out.println("Error: Account with ID " + account.getId() + " already exists!");
                return;
            }
        }

        accounts.add(account);
        System.out.println("Account created successfully for " + account.getName());
    }


    public Account getAccountById(String id) {
        for (Account acc : accounts) {
            if (acc.getId().equals(id)) {
                return acc;
            }
        }
        return null; // not found
    }


    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts); // return copy to protect original list
    }


    public int getTotalAccounts() {
        return accounts.size();
    }
}