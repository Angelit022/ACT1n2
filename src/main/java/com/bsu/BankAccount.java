package com.bsu;

public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public boolean deposit(double amount) {

        if (amount <= 0)
            return false;

        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {

        if (amount <= 0 || amount > balance)
            return false;

        balance -= amount;
        return true;
    }

    public String displayAccountInfo() {

        return "Account Holder : " + accountHolder +
                "\nAccount Number : " + accountNumber +
                "\nBalance : ₱" + String.format("%.2f", balance);
    }
}