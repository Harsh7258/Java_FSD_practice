package com.java.main_examples.solidexs.srp;

public class EmployeeStruct {
    private String name;
    private String email;
    private int uid;

    // single reponsibilty principle :represents only employee data
    public EmployeeStruct(String name, String email, int uid) {
        this.name = name;
        this.email = email;
        this.uid = uid;
    }

    @Override
    public String toString() {
        return "EMain{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", uid=" + uid +
                '}';
    }
}
