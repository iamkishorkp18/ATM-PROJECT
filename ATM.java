package com.atm;

import java.util.Scanner;

public class ATM implements ATMOperations {
    private UserAccount user;
    private TransactionHistory history;

    public ATM(UserAccount user) {
        this.user = user;
        this.history = new TransactionHistory();
    }

    public boolean authenticate(String userId, String pin) {
        return user.getUserId().equals(userId) && user.getPin().equals(pin);
    }

    public void showMenu(Scanner sc) {
        int choice;

        do {
            System.out.println("\n========= ATM MENU =========");
            System.out.println("1. Transactions History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Choose an option: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    transactionHistory();
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    withdraw(withdrawAmount);
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    deposit(depositAmount);
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter recipient name: ");
                    String recipient = sc.nextLine();
                    System.out.print("Enter amount to transfer: ");
                    double transferAmount = sc.nextDouble();
                    transfer(recipient, transferAmount);
                    break;

                case 5:
                    System.out.println("Thank you for using ATM!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            user.deposit(amount);
            history.addTransaction("Deposited: ₹" + amount);
            System.out.println("Deposit successful. Current Balance: ₹" + user.getBalance());
        } else {
            System.out.println("Invalid amount.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (user.withdraw(amount)) {
            history.addTransaction("Withdrawn: ₹" + amount);
            System.out.println("Withdrawal successful. Current Balance: ₹" + user.getBalance());
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public void transfer(String recipient, double amount) {
        if (user.withdraw(amount)) {
            history.addTransaction("Transferred ₹" + amount + " to " + recipient);
            System.out.println("Transfer successful to " + recipient);
            System.out.println("Current Balance: ₹" + user.getBalance());
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    @Override
    public void transactionHistory() {
        history.showHistory();
    }
}