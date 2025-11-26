package com.java.virtusa.demo.tasks;

import java.util.Scanner;

public class Task4 {
    // check for invalid email and if not then handling it

    public static void checkEmail(String em) throws Task4InvalidLength, Task4InvalidEmail {
//        boolean valid = em.contains("@");
//        String[] userName = em.split("@");
//        int lengthOfName = userName[0].length();

        int i = em.indexOf('@');
        if(i == -1){
            throw new Task4InvalidEmail("Your Email ID is invalid. Please check!!");
        } else if(em.substring(0, i).length() <= 8 || em.substring(0, i).length() >= 14){
            throw new Task4InvalidLength("User name is too short. Please try again!!");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your email here: ");
        String email = sc.nextLine();

        try {
            checkEmail(email);
            System.out.println("Correct email!!");
        } catch (ArithmeticException | Task4InvalidLength | Task4InvalidEmail e) {
            System.err.println("Error in email!! "+e.getMessage());
        }
    }
}
