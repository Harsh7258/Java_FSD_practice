package com.java.jdk8Features.streams;

import com.java.collectionsPrac.jdk8F.Students;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlatmapEx2 {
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

        System.out.println("Print Names only");
        list.stream().flatMap(emp ->
                Stream.of(emp.getName())).collect(Collectors.toList()).forEach(System.out::println);

        System.out.println("All Students Records are  ");
        list.stream().flatMap(emp ->
                        Stream.of(String.valueOf(emp.getAge()), emp.getId(), String.valueOf(emp.getPercentage()))).
                collect(Collectors.toList()).forEach(System.out::println);
    }
}
