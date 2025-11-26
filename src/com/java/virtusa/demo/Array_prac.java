package com.java.virtusa.demo;

import java.util.*;

public class Array_prac {
    public static void funcArr(ArrayList<Integer> arr){
        int n = arr.size();
        if(n == 1){
            System.out.println("size is one");
        }

        int minVal = Integer.MAX_VALUE;
        int maxVal = Integer.MIN_VALUE;

        for(int val : arr){
            if(val > maxVal){
                maxVal = val;
            } else if(val < minVal){
                minVal = val;
            }
        }

        System.out.println("Min: "+ minVal + " "+ "Max: "+ maxVal);
    }
    public static void main(String[] args) {
        ArrayList<Integer> inArr = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Input size: ");
        int n = sc.nextInt();

        System.out.print("Add elements: ");
        for(int i=0; i<n; i++){
            int el = sc.nextInt();
            inArr.add(el);
        }

        funcArr(inArr);
    }
}
