package com.java.main_examples.solidexs.ocp;

public class TwoWayAuth implements Authentication{

    // extension to authenticaiton
    @Override
    public String emailAuth(String emailAuth) {
        return "Using two way authetication: "+emailAuth+" and number linked to email";
    }
}
