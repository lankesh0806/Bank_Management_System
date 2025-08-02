package Bank_Management_System;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private List<String> transactionHistory;

    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with initial deposit: ₹" + balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: ₹" + amount + " | New Balance: ₹" + balance);
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            transactionHistory.add("Failed Withdrawal: ₹" + amount + " | Insufficient Balance");
            return false;
        }
        balance -= amount;
        transactionHistory.add("Withdrawn: ₹" + amount + " | New Balance: ₹" + balance);
        return true;
    }

    public void displayAccountInfo() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: ₹" + balance);
    }

    public void showTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolderName + ":");
        for (String entry : transactionHistory) {
            System.out.println(entry);
        }
    }

    public boolean login(String name) {
        return this.accountHolderName.equalsIgnoreCase(name);
    }
}
