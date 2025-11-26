package com.java.collectionsPrac.jdk8F;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * Function interface - take on arguments and returns result, used for transforming data
 * Function<Integer, Integer> obj = (value) -> code;
 * **/
public class FunctionEx {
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

        Function<Students, String> record1 = (s) -> s.getName();
        list.stream().map(record1).forEach(System.out::println);

        Function<Students, Integer> record2 = (s) -> s.getAge();
        list.stream().map(record2).forEach(System.out::println);

        Function<Students, String> record3 = (s) -> s.getPercentage() + " ID: "+s.getId();
        list.stream().map(record3).forEach(System.out::println);

        Function<Students, Double> incr = e -> e.getPercentage() * 1.10;
        Function<Double,String> toString = s -> " Updated percentage " + s;

        System.out.println("Multiple students Records are   ");

        list.stream().map(incr.andThen(toString)).forEach(System.out::println);
    }
}
