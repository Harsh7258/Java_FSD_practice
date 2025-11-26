package com.java.main_examples.solidexs.ocp;

public class NumberAuth implements Authentication {

    // extension to authenticaiton
    @Override
    public String emailAuth(String emailAuth) {
        return "Used number authentication associated with email: "+emailAuth+". OTP SENT ON NO.!!";
    }
}
