package com.java.jdk8Features.functionalInter;

import java.util.Scanner;

public class Main2 {
    public static String subStr(String str, int n){
        return str.substring(0, n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        StringProcess process = (e, val) -> System.out.println("String: "+ e)
        StringProcess process = Main2::subStr;
        System.out.println("enter string and value to cut: ");
        String str = sc.nextLine();
        int val = sc.nextInt();
        System.out.println("Processed string using functional interface: "+ process.doSomething(str, val));
    }
}
