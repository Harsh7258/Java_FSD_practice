package com.java.virtusa.demo.oops.Main;

public class Employee {
    // access modifiers
    private String name;
    public int age;
    private String email;
    String position;

    // setters
    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setPosition(String position){
        this.position = position;
    }

    // getters
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public String getEmail(){
        return email;
    }
    public String getPosition(){
        return position;
    }
}
