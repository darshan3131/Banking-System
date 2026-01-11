package com.example.banking;

import java.util.Scanner;

public class BankingApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();           // Our bank object

        boolean running = true;

        System.out.println("=====================================");
        System.out.println("   Welcome to Simple Banking System   ");
        System.out.println("=====================================");

        while (running) {
            printMenu();

            System.out.print("Enter your choice (1-7): ");
            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {
                case 1: // Create new account
                    createAccount(sc, bank);
                    break;

                case 2: // Deposit
                    performDeposit(sc, bank);
                    break;

                case 3: // Withdraw
                    performWithdraw(sc, bank);
                    break;

                case 4: // Transfer
                    performTransfer(sc, bank);
                    break;

                case 5: // View transaction history
                    viewHistory(sc, bank);
                    break;

                case 6: // Show all accounts (admin view)
                    showAllAccounts(bank);
                    break;

                case 7: // Exit
                    System.out.println("\nThank you for using Simple Banking System. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-7.");
            }

            System.out.println("\n-------------------------------------");
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\nBanking Menu:");
        System.out.println("1. Create New Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. View Transaction History");
        System.out.println("6. Show All Accounts (Admin)");
        System.out.println("7. Exit");
    }

    private static void createAccount(Scanner sc, Bank bank) {
        System.out.print("Enter Account ID (unique): ");
        String id = sc.nextLine().trim();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Initial Balance: ");
        double balance;
        try {
            balance = Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount!");
            return;
        }

        Account newAccount = new Account(id, name, balance);
        bank.addAccount(newAccount);
    }

    private static void performDeposit(Scanner sc, Bank bank) {
        Account acc = findAccount(sc, bank);
        if (acc == null) return;

        System.out.print("Enter amount to deposit: ");
        double amount = readDouble(sc);
        if (amount == -1) return;

        acc.deposit(amount);
    }

    private static void performWithdraw(Scanner sc, Bank bank) {
        Account acc = findAccount(sc, bank);
        if (acc == null) return;

        System.out.print("Enter amount to withdraw: ");
        double amount = readDouble(sc);
        if (amount == -1) return;

        acc.withdraw(amount);
    }

    private static void performTransfer(Scanner sc, Bank bank) {
        System.out.println("From account:");
        Account from = findAccount(sc, bank);
        if (from == null) return;

        System.out.println("To account:");
        Account to = findAccount(sc, bank);
        if (to == null) return;

        System.out.print("Enter amount to transfer: ");
        double amount = readDouble(sc);
        if (amount == -1) return;

        from.transfer(amount, to);
    }

    private static void viewHistory(Scanner sc, Bank bank) {
        Account acc = findAccount(sc, bank);
        if (acc == null) return;

        System.out.println("\nTransaction History for " + acc.getName() + " (" + acc.getId() + ")");
        System.out.println("------------------------------------------------------------");

        if (acc.getTransactionHistory().isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction t : acc.getTransactionHistory()) {
                System.out.println(t);
            }
        }
    }

    private static void showAllAccounts(Bank bank) {
        System.out.println("\nAll Accounts in Bank (" + bank.getTotalAccounts() + " total)");
        System.out.println("--------------------------------------------");

        for (Account a : bank.getAllAccounts()) {
            System.out.printf("%-12s  %-20s  Balance: %.2f\n",
                    a.getId(), a.getName(), a.getBalance());
        }
    }

    // Helper method to find account by ID
    private static Account findAccount(Scanner sc, Bank bank) {
        System.out.print("Enter Account ID: ");
        String id = sc.nextLine().trim();

        Account acc = bank.getAccountById(id);
        if (acc == null) {
            System.out.println("Account not found!");
        }
        return acc;
    }

    // Safe way to read double amount
    private static double readDouble(Scanner sc) {
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount format!");
            return -1;
        }
    }
}