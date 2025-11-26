package com.java.virtusa.demo.tasks;

import java.util.Scanner;

public class Task2 {
    // encapsulated data
    private int[] vals = new int[] {1000, 500, 100, 50, 10, 5, 1};
    private String[] roman = new String[] { "M", "D", "C", "L", "X", "V", "I" };

    public String convert(int num){
        // range
        if(num < 1 || num > 9999){
            return "Number is not in range";
        }

        StringBuilder str = new StringBuilder(); // customizing the string

        for(int i=0; i<vals.length; i++){
            while(num >= vals[i]){
                str.append(roman[i]);
                num -= vals[i]; // decrement the input
            }
        }

        return str.toString();
    }

    public static void main(String[] args) {
        System.out.print("Enter number to convert: ");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        Task2 t = new Task2();
        System.out.println("Converted number to roman: "+t.convert(number));

    }
}
