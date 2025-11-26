package com.java.genericsPrac;

public class CustomGen<T> {
    private T value;

    public CustomGen(T val){
        this.value = val;
    }

    public T show(){
        return value;
    }
}
