package com.java.main_examples.solidexs.srp;

public class Main {
    public static void main(String[] args) {
        EmployeeStruct e = new EmployeeStruct("Intellij", "intellij@gmail.com", 75848);

        EmployeeArr em = new EmployeeService();
        String employee = em.addEmployee(e);
        System.out.println(employee);
    }
}
