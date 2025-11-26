package com.java.main_examples.solidexs.ocp;

public class GitHubAuth implements Authentication{

    // extension to authenticaiton
    @Override
    public String emailAuth(String emailAuth) {
        return "Used github authentication linked with: "+emailAuth+". LINK SENT!!";
    }
}
