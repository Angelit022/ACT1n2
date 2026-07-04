package com.bsu;

public class BankAccountTest {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(
                "123456789",
                "Mark Bunyi",
                1500.0);

        System.out.println("=== Initial Account Information ===");
        account.displayAccountInfo();

        System.out.println();

        account.deposit(500);

        account.withdraw(300);

        System.out.println();

        System.out.println("=== Updated Account Information ===");
        account.displayAccountInfo();

    }
}