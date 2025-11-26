package com.java.main_examples.threadEx;

class Testing implements Runnable{

    @Override
    public void run() {
        System.out.println("testing is done using runnable");
        try {
            System.out.println("sleep 2sec");
            for (int i = 0; i < 3; i++) {
                System.out.println("testing is done using runnable "+i);
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
public class ThreadEx2 {
    public static void main(String[] args) {
        Testing t = new Testing();
        t.run();
    }
}
