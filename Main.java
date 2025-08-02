package Bank_Management_System;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankManagementSystem bank = new BankManagementSystem();
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n====== Welcome to Bank Management System ======");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Create Account");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Admin Password: ");
                    String adminPass = sc.nextLine();
                    if (adminPass.equals("admin123")) {
                        int adminChoice;
                        do {
                            System.out.println("\n--- Admin Panel ---");
                            System.out.println("1. View All Accounts");
                            System.out.println("2. Delete Account");
                            System.out.println("3. Back");
                            System.out.print("Enter choice: ");
                            adminChoice = sc.nextInt();
                            sc.nextLine();

                            switch (adminChoice) {
                                case 1:
                                    bank.displayAllAccounts();
                                    break;
                                case 2:
                                    System.out.print("Enter Account Number to Delete: ");
                                    String delAcc = sc.nextLine();
                                    if (bank.deleteAccount(delAcc)) {
                                        System.out.println("✅ Account deleted successfully.");
                                    } else {
                                        System.out.println("❌ Account not found.");
                                    }
                                    break;
                                case 3:
                                    break;
                                default:
                                    System.out.println("Invalid choice.");
                            }
                        } while (adminChoice != 3);
                    } else {
                        System.out.println("❌ Invalid Admin Password!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    BankAccount user = bank.loginCustomer(accNo, name);
                    if (user != null) {
                        int custChoice;
                        do {
                            System.out.println("\n--- Customer Panel ---");
                            System.out.println("1. View Account");
                            System.out.println("2. Deposit");
                            System.out.println("3. Withdraw");
                            System.out.println("4. Check Balance");
                            System.out.println("5. Transaction History");
                            System.out.println("6. Logout");
                            System.out.print("Enter choice: ");
                            custChoice = sc.nextInt();

                            switch (custChoice) {
                                case 1:
                                    user.displayAccountInfo();
                                    break;
                                case 2:
                                    System.out.print("Enter amount to deposit: ");
                                    double dep = sc.nextDouble();
                                    user.deposit(dep);
                                    System.out.println("✅ Amount deposited.");
                                    break;
                                case 3:
                                    System.out.print("Enter amount to withdraw: ");
                                    double with = sc.nextDouble();
                                    if (user.withdraw(with)) {
                                        System.out.println("✅ Withdrawal successful.");
                                    } else {
                                        System.out.println("❌ Insufficient balance.");
                                    }
                                    break;
                                case 4:
                                    System.out.println("Current Balance: ₹" + user.getBalance());
                                    break;
                                case 5:
                                    user.showTransactionHistory();
                                    break;
                                case 6:
                                    System.out.println("🔒 Logged out.");
                                    break;
                                default:
                                    System.out.println("Invalid choice.");
                            }
                        } while (custChoice != 6);
                    } else {
                        System.out.println("❌ Invalid credentials!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String newAcc = sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter Initial Deposit: ");
                    double deposit = sc.nextDouble();
                    bank.createAccount(newAcc, newName, deposit);
                    break;

                case 4:
                    System.out.println("Exiting System. Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

