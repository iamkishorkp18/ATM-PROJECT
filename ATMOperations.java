package com.atm;

public interface ATMOperations {
    void deposit(double amount);
    void withdraw(double amount);
    void transfer(String recipient, double amount);
    void transactionHistory();
}