package com.java.jdk8Features.lambdaExpressions;

interface LambEx{
    void show();
}
interface LambEx2{
    String userName(String name);
}
public class Main {

    public static void main(String[] args) {
        // Lamba Expression - help to write clear and consise code, enables passing code as parameters
        // denoted as -> operator
        // can do calculation and all using lambda expressions
        LambEx obj1 = () -> System.out.println("hyy");
        LambEx obj2 = () -> System.out.println("bye");
        LambEx obj3 = () -> System.out.println("ohh");

        obj1.show();
        obj2.show();
        obj3.show();

        // LambEx2 u1 = function that takes (name) and returns a String
        LambEx2 u1 = (name) -> { // passing parameter
            if(name.length() > 5){
                return "Your name is: "+name;
            } else {
                return "Name is small...";
            }
        };
        System.out.println(u1.userName("fshfhsdf")); // not using scanner for input.
        System.out.println(u1.userName("erwe"));
        System.out.println(u1.userName("hgjfd"));
    }
}
