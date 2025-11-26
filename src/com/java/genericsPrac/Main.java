package com.java.genericsPrac;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        // list using generics
        List<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i < 7; i++) {
            list.add(i);
//            list.add("aba");
//            because of Generics <T> -> <Integer> list can't have String or other data types
        }
        System.out.print("This is generic list<>: "+list);
        System.out.println();

        // set using generics
        Set<String> set = new HashSet<String>();
        set.add("abba");
        set.add("abbc");
        set.add("abbcb");
        set.add("abba");
        set.add("abbc");
        set.add("abbcb");
        set.add("no dups");
//        set.add(45); cant be used

        System.out.println("Set using <>: insertion order is not fixed");
        for(String str : set) System.out.println(str);
    }
}
