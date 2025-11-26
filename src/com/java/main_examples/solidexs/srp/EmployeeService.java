package com.java.main_examples.solidexs.srp;

public class EmployeeService implements EmployeeArr {
    @Override
    public String addEmployee(EmployeeStruct employeeStruct) {
        System.out.println("Employee Srevice: "+employeeStruct);
        return "Using SRP!!";
    }
}
