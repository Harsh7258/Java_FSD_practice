package com.java.collectionsPrac;

import java.util.*;

public class ListPlayers {
    public static void main(String[] args) {
        List p1 = new ArrayList();
        p1.add(new Team(242, "Vini", "LW", 7));
        p1.add(new Team(241, "Jude", "AM", 5));
        p1.add(new Team(240, "Cama", "DM", 6));
        p1.add(new Team(241, "Jude", "AM", 5));

        System.out.println("List of players using LIST: ");
        for(Object ob : p1){
            System.out.println(ob);
        }

        System.out.println();

        // making list of players using set -> to the duplicate
        Set p2 = new HashSet();
        p2.add(new Team(242, "Vini", "LW", 7));
        p2.add(new Team(241, "Jude", "AM", 5));
        p2.add(new Team(240, "Cama", "DM", 6));

        p2.add(new Team(241, "Jude", "AM", 5));
        // didn't remove the duplicate because of hashcode and equals method
        // we have to override the hashcode and equals

        System.out.println("List of players using SET: overriden the hashcode & equals");
        for(Object ob : p2){
            System.out.println(ob);
        }
    }
}
