package com.java.jdk8Features.functionalInter;

import java.util.*;

@FunctionalInterface // contains only one abstract method
interface FuncInter{
    String clubs(int rank);
    // passing another abstract method gives error
    // String rank(int r);
}
public class Main {
    public static void main(String[] args) {
        System.out.println("Enter club rank: ");
        Scanner sc = new Scanner(System.in);
        int rank = sc.nextInt();
        FuncInter fi = (r) -> {
            return switch (r) {
                case 1 -> "Inter milan";
//                    break;
                case 2 -> "AC Milan";
//                    break;
                case 3 -> "Juventus";
//                    break;
                case 4 -> "Napoli";
//                break;
                default -> "Invalid rank";
            };
        };

        System.out.println("Club of rank: "+rank+ " is "+fi.clubs(rank));
    }
}
