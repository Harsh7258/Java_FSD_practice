package com.java.virtusa.demo.tasks.task5;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankMain {
    static ExecutorService service;
    static BankAccount acc;
    static Scanner sc;

    static {
        service = Executors.newFixedThreadPool(7);
        acc = new BankAccount();
        sc = new Scanner(System.in);
    }

    public static void gpayDeposit(){
        Gpay gpay = new Gpay(acc);
        System.out.println("Enter amount to deposit: ");
        int amt = sc.nextInt();
        Callable<Integer> task = () -> {
            int newBal = gpay.sendAmt(amt);
            System.out.println(Thread.currentThread().getName()
                    + " Deposited via GPay: " + amt + " New Balance: " + newBal);
            return newBal;
        };

        service.submit(task);
        System.out.println("SENT!!");
    }
    public static void phonepeDeposit(){
        Phonepe phonepe = new Phonepe(acc);
        System.out.println("Enter amount to deposit: ");
        int amt = sc.nextInt();
        Callable<Integer> task = () -> {
            int newBal = phonepe.sendAmt(amt);
            System.out.println(Thread.currentThread().getName()
                    + " Deposited via Phonepe: " + amt + " New Balance: " + newBal);
            return newBal;
        };
        service.submit(task);
        System.out.println("SENT!!");
    }
    public static void paytmDeposit(){
        Paytm paytm = new Paytm(acc);
        System.out.println("Enter amount to deposit: ");
        int amt = sc.nextInt();
        Callable<Integer> task = () -> {
            int newBal = paytm.sendAmt(amt);
            System.out.println(Thread.currentThread().getName()
                    + " Deposited via Paytm: " + amt + " New Balance: " + newBal);
            return newBal;
        };
        service.submit(task);
        System.out.println("SENT!!");
    }
    public static void bycardDeposit(){
        ByCard card = new ByCard(acc);
        System.out.println("Enter amount to deposit: ");
        int amt = sc.nextInt();
        Callable<Integer> task = () -> {
            int newBal = card.sendAmt(amt);
            System.out.println(Thread.currentThread().getName()
                    + " Deposited via Card: " + amt + " New Balance: " + newBal);
            return newBal;
        };
        service.submit(task);
        System.out.println("SENT!!");
    }

    public static void withdrawAmount() {
        BankWithdraw wd = new BankWithdraw(acc);

        System.out.print("Enter amount to withdraw: ");
        int amt = sc.nextInt();

        Callable<Integer> task = () -> {
            int newBal = wd.withdrawAmt(amt);
            System.out.println(Thread.currentThread().getName()
                    + " Withdrawn: " + amt + " New Balance: " + newBal);
            return newBal;
        };

        service.submit(task);
    }

    public static void main(String[] args) {
        int num;
        do{
            System.out.println("Leave details options: ");
            System.out.println("1. GPay Deposit");
            System.out.println("2. Paytm Deposit");
            System.out.println("3. PhonePe Deposit");
            System.out.println("4. Card Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Exit");
            System.out.println("Enter your choice");
            num = sc.nextInt();
            switch(num) {
                case 1 :
                    gpayDeposit();
                    break;
                case 2 :
                    paytmDeposit();
                    break;
                case 3 :
                    phonepeDeposit();
                    break;
                case 4 :
                    bycardDeposit();
                    break;
                case 5 :
                    try {
                        withdrawAmount();
                    } catch (AmtException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
                case 6 :
                    System.exit(0);
            }
        } while(true);
    }
}
