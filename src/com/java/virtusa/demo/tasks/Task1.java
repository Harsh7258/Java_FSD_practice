package com.java.virtusa.demo.tasks;

import java.util.Scanner;

public class Task1 {
    public double generateBill(int val){
        double amt;

        // 90 -> 1rs
        // 90 + [60] = 91 < 150 -> 1.5rs
        // 90 + 60 + [50] = 151 < 200 -> 2rs
        // 90 + 60 + 50 + [40] = 201 < 240 -> 2.5rs
        // 90 + 60 + 50 + 40 + [] = > 240 -> 3rs

        // 0 -> 90
        if(val <= 90){
//            System.out.println("down then 90");
            amt = val * 1.0;
        } else if(val <= 150){ // 91 -> 150
//            System.out.println("down then 150");
            amt = (90 * 1.0) + ((val - 90) * 1.5);
        } else if(val <= 200){ // 151 -> 200
//            System.out.println("down then 200");
           amt = (90 * 1.0) + (60 * 1.5) + ((val - 150) * 2.0);
        } else if(val <= 240){ // 201 -> 240
//            System.out.println("down then 240");
            amt = (90 * 1.0) + (60 * 1.5) + (50 * 2.0) + ((val - 200) * 2.5);
        } else { // > 240
//            System.out.println("above 240");
            amt = (90 * 1.0) + (60 * 1.5) + (50 * 2.0) + (40 * 2.5) + ((val - 240) * 3.0);
        }
        return amt;
    }

    // using switch --> but same recurrence maths
    public double switchBill(int val){
        double rate = 0;
        if(val <= 90) rate = 1.0;
        else if (val <= 150) rate = 1.5;
        else if(val <= 200) rate = 2.0;
        else if(val <= 240) rate = 2.5;
        else rate = 3.0;

        // not accept double types
        double amt = switch ((int)(rate*10)) {
            case 10 -> val * 1.0;
            case 15 -> (90 * 1.0) + ((val - 90) * rate);
            case 20 -> (90 * 1.0) + (60 * 1.5) + ((val - 150) * rate);
            case 25 -> (90 * 1.0) + (60 * 1.5) + (50 * 2.0) + ((val - 200) * 2.5);
            case 30 -> (90 * 1.0) + (60 * 1.5) + (50 * 2.0) + (40 * 2.5) + ((val - 240) * rate);
            default -> rate;
        };

        return amt;
    }

    public double generateBill2(int val){
        double amt = 0;
        double rate = 0;

        if(val <= 90){
            rate = 1.0;
            amt = val * rate;
        }

        if(val > 90){
            rate = 1;
            amt = 90 * rate;
            if (val - 150 >= 0) {
                rate = 1.5;
                amt = amt + (60 * rate);
            } else {
                rate = 1.5;
                amt = amt + (val - 90) * rate;
            }
        }

        return rate;
    }

    public static void main(String[] args) {
        Task1 t = new Task1();
        System.out.print("Enter units of bill: ");
        Scanner sc = new Scanner(System.in);
        int units = sc.nextInt();
        System.out.println(" Generated bill: "+t.switchBill(units));
    }
}
