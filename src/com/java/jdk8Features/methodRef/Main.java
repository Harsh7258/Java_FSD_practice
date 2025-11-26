package com.java.jdk8Features.methodRef;

import java.util.Scanner;

@FunctionalInterface
interface ICalc {
    int calc(int a, int b);
}

class Calculation {
    public int sum(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public int mult(int a, int b) {
        return a * b;
    }
}

public class Main {
    public static void main(String[] args) {
        int a, b;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 2 Numbers  : ");
        a =  input.nextInt();
        b =  input.nextInt();
        Calculation calc = new Calculation();

        // method reference - allows to refer a method from another method, like varibales
        ICalc obj1 = calc::sum; // method reference using ::
        System.out.println("Sum is: " + obj1.calc(a, b)+ " [referred by Calculation class]");

        obj1 = calc::sub;
        System.out.println("Subtraction is: " + obj1.calc(a, b)+ " [referred by Calculation class]");

        obj1 = calc::mult;
        System.out.println("Multiplication is: " + obj1.calc(a, b)+ " [referred by Calculation class]");
    }
}
