package com.java.main_examples.solidexs.ocp;

public class DirectEmail implements Authentication {

    // extension to authenticaiton
    @Override
    public String emailAuth(String emailAuth) {
        return "Used email authentication: "+ emailAuth+". OTP SENT!!";
    }
}
