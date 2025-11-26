package com.java.virtusa.demo.tasks.task5;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

//class Withdraw{
//
//}
public class BankWithdraw {
    BankAccount acc;
    private final Lock lock = new ReentrantLock();

    public BankWithdraw(BankAccount acc){
        this.acc = acc;
    }

    public int withdrawAmt(int amount) throws AmtException {
        lock.lock();
        try {
            if(acc.getBalance() >= amount){
                acc.setBalance(acc.getBalance()-amount);
            } else {
                throw new AmtException("Account has insufficient balance!!");
            }

            return acc.getBalance();
        } finally {
            lock.unlock();
        }
    }

//    public static void main(String[] args) {
//        ExecutorService service = Executors.newFixedThreadPool(7);
//        Withdraw draw = new Withdraw();
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter Amount for First Transfer  ");
//        int a1 = sc.nextInt();
//        System.out.println("Enter Amount for Second Transfer  ");
//        int a2 = sc.nextInt();
//        System.out.println("Enter Amount for Third Transfer  ");
//        int a3 = sc.nextInt();
//        System.out.println("Enter Amount for Fourth Transfer  ");
//        int a4 = sc.nextInt();
//
//        Callable<Integer> deposit1 = () -> {
//            int newBalance = draw.withdrawAmt(a1);
//            System.out.println(Thread.currentThread().getName() + " Sending Amount " +a1+ " New Balance: " + newBalance);
//            return newBalance;
//        };
//
//        Callable<Integer> deposit2 = () -> {
//            int newBalance = draw.withdrawAmt(a2);
//            System.out.println(Thread.currentThread().getName() + " Sending Amount " +a2+ " New Balance: " + newBalance);
//            return newBalance;
//        };
//
//        Callable<Integer> deposit3 = () -> {
//            int newBalance = draw.withdrawAmt(a3);
//            System.out.println(Thread.currentThread().getName() + " Sending Amount " +a3+ " New Balance: " + newBalance);
//            return newBalance;
//        };
//
//        Callable<Integer> deposit4 = () -> {
//            int newBalance = draw.withdrawAmt(a4);
//            System.out.println(Thread.currentThread().getName() +  " Sending Amount " +a4+ " New Balance: " + newBalance);
//            return newBalance;
//        };
//
//        Future<Integer> f1 = service.submit(deposit1);
//        Future<Integer> f2 = service.submit(deposit2);
//        Future<Integer> f3 = service.submit(deposit3);
//        Future<Integer> f4 = service.submit(deposit4);
//
//        List<Future<Integer>> futures = Arrays.asList(f1,f2,f3,f4);
//
//        service.shutdown();
//    }
}
