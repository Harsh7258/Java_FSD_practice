package com.java.jdk8Features.streams;

public class Data {
    private String name;
    private boolean available;
    private int codeNo;

    public Data(){};

    public Data(String name, boolean available, int codeNo) {
        this.name = name;
        this.available = available;
        this.codeNo = codeNo;
    }

    public String getName() {
        return name;
    }

//    public void setName(String name) {
//        this.name = name;
//    }

    public boolean isAvailable() {
        return available;
    }

//    public void setAvailable(boolean available) {
//        this.available = available;
//    }

    public int getCodeNo() {
        return codeNo;
    }

//    public void setCodeNo(int codeNo) {
//        this.codeNo = codeNo;
//    }
}
