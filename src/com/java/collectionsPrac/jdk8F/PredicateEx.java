package com.java.collectionsPrac.jdk8F;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/** JDK8 has predefined FUNCTIONAL INTERFACES -
 * 1. Consumer<> - Consumer<Class> name = () -> {}
 * 2. Predicate<> - Predicate<Object> obj1 = (value) -> condition;
 * PredicateEx example of predicate - returns true or false based on condition
 * commonly used in filtering process in streams
 * **/
public class PredicateEx {
    public static void main(String[] args) {
        List<Students> list = new ArrayList<Students>();
        list.add(new Students("student1", 22, 69.36, "SST456"));
        list.add(new Students("student2", 21, 79.86, "SST457"));
        list.add(new Students("student3", 22, 89.16, "SST458"));
        list.add(new Students("student4", 23, 63.66, "SST459"));
        list.add(new Students("student5", 20, 85.93, "SST460"));
        list.add(new Students("student2", 21, 79.86, "SST457"));
        list.add(new Students("student6", 21, 79.86, "SST462"));
        list.add(new Students("student4", 23, 63.66, "SST459"));
        list.add(new Students("student7", 23, 63.66, "SST463"));
        list.add(new Students("student1", 22, 85.93, "SST456"));

        Predicate<String> str = (s) -> s.contains("@");
        System.out.println("Predicate boolean: " + str.test("kerkrw@dhd")); // true
        System.out.println("Predicate boolean: " + str.test("kerkrwdhd")); // false

        // filtering using predicate
        Predicate<Students> record1 = (s) -> s.getAge() > 21;
        System.out.println("student age above >21: ");
        list.stream().filter(record1).forEach(System.out::println);


    }
}
