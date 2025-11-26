package com.java.jdk8Features.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapMain {
    public static void main(String[] args) {
        List<Data> list = Arrays.asList(
                new Data("user1", true, 101),
                new Data("user2", false, 102),
                new Data("user3", true, 103),
                new Data("user4", true, 104),
                new Data("user5", false, 105),
                new Data("user6", true, 107)
        );

        List<String> users = list.stream().map(Data::getName).toList();
        // MAP: convert Data → String (extract name)
//        List<String> names = list.stream()
//                .map(data -> data.getName())  // extract name
//                .collect(Collectors.toList());

        users.forEach(System.out::println);
        // print results
//        names.forEach(name -> System.out.println(name));
    }
}
