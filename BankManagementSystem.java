package Bank_Management_System;

import java.util.*;

public class BankManagementSystem {
    private List<BankAccount> accounts = new ArrayList<>();

    public void createAccount(String accNo, String name, double initialDeposit) {
        accounts.add(new BankAccount(accNo, name, initialDeposit));
        System.out.println("✅ Account created successfully!");
    }

    public BankAccount findAccount(String accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accNo)) {
                return acc;
            }
        }
        return null;
    }

    public boolean deleteAccount(String accNo) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            accounts.remove(acc);
            return true;
        }
        return false;
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for (BankAccount acc : accounts) {
                acc.displayAccountInfo();
                System.out.println("-------------------");
            }
        }
    }

    public BankAccount loginCustomer(String accNo, String name) {
        BankAccount acc = findAccount(accNo);
        if (acc != null && acc.login(name)) {
            return acc;
        }
        return null;
    }
}

