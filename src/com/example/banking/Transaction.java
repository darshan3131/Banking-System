package com.example.banking;

import java.util.Date;

/**
 * Represents a single banking transaction
 * Every deposit, withdrawal, or transfer creates one of these
 */
public class Transaction {

    private String type;          // "DEPOSIT", "WITHDRAWAL", "TRANSFER"
    private double amount;        // Amount involved in the transaction
    private double balanceAfter;  // Balance after this transaction happened
    private Date timestamp;       // When the transaction occurred
    private String description;   // Extra info (e.g. "Deposit of 5000", "Transfer to ACC123")

    /**
     * Constructor - creates new transaction record
     */
    public Transaction(String type, double amount, double balanceAfter, String description) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = new Date();          // current time automatically
        this.description = description;
    }

    // ─── Getters ─────────────────────────────────────────────────────

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Very useful method: how the transaction will look when printed
     */
    @Override
    public String toString() {
        return String.format(
                "[%tF %tT] %-12s %10.2f   Balance: %10.2f   %s",
                timestamp, timestamp,   // date and time
                type,
                amount,
                balanceAfter,
                description
        );
    }
}