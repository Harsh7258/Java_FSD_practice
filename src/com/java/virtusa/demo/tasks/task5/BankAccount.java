package com.java.virtusa.demo.tasks.task5;

public class BankAccount {
    private int balance = 50000;

    public BankAccount(){}
    public BankAccount(int balance) {
        this.balance = balance;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
}
