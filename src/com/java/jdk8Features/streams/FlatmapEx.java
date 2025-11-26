package com.java.jdk8Features.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlatmapEx {
    public static void main(String[] args) {
        List<String > list1 = Arrays.asList("user1", "user2", "user3");
        List<String > list2 = Arrays.asList("user4", "user5", "user6");
        List<String > list3 = Arrays.asList("user7", "user8", "user9");

        List<List<String >> all = Arrays.asList(list1, list2, list3);
        all.forEach(System.out::println);

        // FLATMAP - .flatMap()
        List<String> flatEx = all.stream().flatMap(x ->  x.stream()).collect(Collectors.toList());
        flatEx.forEach(System.out::println);
    }
}
