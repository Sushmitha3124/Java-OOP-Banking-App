package com.skillaudit.bank;

public class BankService {

    private SavingsAccount account;

    public void createAccount(int accNo, String name, double balance) {
        account = new SavingsAccount(accNo, name, balance);
        System.out.println("Account created successfully!");
    }

    public void deposit(double amount) {
        account.deposit(amount);
    }

    public void withdraw(double amount) {
        account.withdraw(amount);
    }

    public void showBalance() {
        System.out.println("Current Balance: ₹" + account.getBalance());
    }
}