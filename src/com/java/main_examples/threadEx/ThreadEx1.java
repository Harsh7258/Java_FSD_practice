package com.java.main_examples.threadEx;

class NonPrime extends Thread{

    @Override
    public void run() {
        for (int n = 2; n <= 20; n++) {
            boolean isPrime = true;
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (!isPrime) {
                System.out.println("non-primes: " + n);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
class Prime extends Thread{
    @Override
    public void run() {
        for (int n = 2; n <= 20; n++) {
            boolean isPrime = true;
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.println("primes: " + n);
                try {
                    Thread.sleep(1000); // sleep() - waits the thread
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
public class ThreadEx1 {
    public static void main(String[] args) {
        Thread th1 = new Prime(); // thread creation
        Thread th2 = new NonPrime();

        th1.start(); // start() - starts executing the threads
        th2.start();
    }
}
