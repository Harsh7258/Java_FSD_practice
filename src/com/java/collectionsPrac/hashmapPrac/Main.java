package com.java.collectionsPrac.hashmapPrac;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HashMap<Integer, String> mp = new HashMap<Integer, String>();
        mp.put(8340, "$%##hfj%$");
        mp.put(8341, "$#%*^@$^&");
        mp.put(8342, "%^%^#@#$$!");
        mp.put(8343, "^#$%$%#^%^");

        Scanner sc = new Scanner(System.in);
//        System.out.println("enter the code: ");
//        int key = sc.nextInt();
//        String res;
//        res = mp.getOrDefault(key, "no hashed code..");
//        System.out.println("Hashed code "+ key+" is: "+res);

        HashMap<String,String> data = new HashMap<String,String>();
        data.put("Harsh","Naidu");
        data.put("Priya","Darshini");
        data.put("Chandra","Sekhar");
        data.put("Akthitha","Merugu");
        data.put("Subham","Pathak");

//        String user, pwd, res;
//        System.out.println("Enter UserName and Password:   ");
//        user = sc.next();
//        pwd = sc.next();
//        res = data.getOrDefault(user, "Invalid Password...");
//        if (res.equals(pwd)) {
//            System.out.println("Correct Credentials: "+user);
//        } else {
//            System.out.println("Incorrect Credentials...");
//        }

        HashMap<Character, Integer> mp2 = new HashMap<>();
        System.out.println("Enter your name: ");
        String str = sc.nextLine();
        for(char c : str.toCharArray()){
            mp2.put(c, mp2.getOrDefault(c, 0)+1);
        }
        for(Map.Entry<Character, Integer> ent : mp2.entrySet()){
            System.out.println(ent.getKey()+" = "+ent.getValue());
        }
    }
}
