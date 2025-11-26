package com.java.main_examples.solidexs.ocp;

public interface Authentication {
    // core implementation of authetication --> CLOSED cannot be modified
    String emailAuth(String emailAuth);
}
