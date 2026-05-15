package com.atm;

public class UserAccount {
    private String name;
    private String userId;
    private String pin;
    private double balance;

    public UserAccount(String name, String userId, String pin, double balance) {
        this.name = name;
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public String getUserId() {
        return userId;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}