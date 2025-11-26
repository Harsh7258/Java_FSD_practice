package com.java.virtusa.demo.tasks;

import java.util.Scanner;

public class Task3 {
    private String num1;
    private String num2;

    public Task3(String num1, String num2){
        this.num1 = num1;
        this.num2 = num2;
    }

    public String multiply(){
        int n = num1.length();
        int m = num2.length();
        return "hdhs";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        String str1 = sc.nextLine();
        System.out.println();
        System.out.print("Enter another number multiply: ");
        String str2 = sc.nextLine();

        Task3 t = new Task3(str1, str2);
        System.out.println("Result of multiplication: "+t.multiply());
    }
}
