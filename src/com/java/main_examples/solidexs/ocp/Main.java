package com.java.main_examples.solidexs.ocp;

public class Main {
    /* open / closed principles --> open for features/updates/extensions but closed for modifications
                                    no changes in base class, behaviour */
    public void printCredentials(String name, String emailId, Authentication authentication, int uid){
        System.out.print("User details info: ");
        System.out.println("Name: "+name+", UserId: "+uid);
        System.out.println("Authorized: "+authentication.emailAuth(emailId));
    }

    public static void main(String[] args) {
        Authentication auth;

        Main user = new Main();

        auth = new DirectEmail();
        user.printCredentials("Harsh", "harsh@gmail.com", auth, 19257);

        auth = new GitHubAuth();
        user.printCredentials("Sancho", "jadon@gmail.com", auth, 25197);

        auth = new NumberAuth();
        user.printCredentials("Prasad", "pra@gmail.com", auth, 25719);

        /* Extended feature/extension */
        auth = new TwoWayAuth();
        user.printCredentials("Virat", "virat@gmail.com", auth, 181818);
    }
}
