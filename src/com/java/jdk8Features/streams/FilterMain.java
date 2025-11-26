package com.java.jdk8Features.streams;

import java.util.*;
import java.util.stream.Collectors;

public class FilterMain {
    public static void main(String[] args) {
        List<Data> list = Arrays.asList(
                new Data("user1", true, 101),
                new Data("user2", false, 102),
                new Data("user3", true, 103),
                new Data("user4", true, 104),
                new Data("user5", false, 105),
                new Data("user6", true, 107)
        );

        List<Data> users = list.stream()
                .filter(Data::isAvailable).toList();
        // replaced .filter(x -> x.isAvailable)

        // FILTER: keep only available items
//        List<Data> availableItems = list.stream()
//                .filter(data -> data.isAvailable())  // filter by boolean
//                .collect(Collectors.toList());

        users.forEach(u -> System.out.println(u.getName() + " is available"));
    }
}
