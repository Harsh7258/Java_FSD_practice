package com.java.collectionsPrac;

import java.util.*;

public class Main {
    /** using various types of collections
     * 1. List ->
     * 2. set ->
     * 3. sorted ->
     *
     * Types can be used without generics as objects
    **/

    public static void main(String[] args) {
        // list type
        List listEx = new ArrayList();
        listEx.add("user1");
        listEx.add("user2");
        listEx.add(3894); // passing int

        System.out.println("Working fine: ");
        for(Object ob : listEx){
            System.out.println(ob);
        }

        // set type
        Set setEx = new HashSet();
        setEx.add("ada");
        setEx.add("ada");
//        setEx.add(45); // passing int
        setEx.add("abbb");
        setEx.add("abbb");

        System.out.println("Working fine: ");
        for(Object ob : setEx){
            System.out.println(ob);
        }

        // sorted set
        SortedSet set2 = new TreeSet();
        set2.add("x");
        set2.add("g");
        set2.add("s");
//        set2.add(47); passing integer through exception error
        set2.add("o");
        set2.add("a");
        set2.add("p");

        System.out.println("Working fine: ");
        for(Object ob : set2){
            System.out.println(ob);
        }
    }
}
