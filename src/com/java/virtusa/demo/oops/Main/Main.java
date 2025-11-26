package com.java.virtusa.demo.oops.Main;

public class Main {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setName("jadon");
        e.setAge(25);
        e.setEmail("jadonsan@gmail.com");
        e.setPosition("Developer");

        System.out.println("Name: "+e.getName()+" Email: "+e.getEmail()+" Age: "+e.getAge()+" Position: "+e.getPosition());
    }
}
