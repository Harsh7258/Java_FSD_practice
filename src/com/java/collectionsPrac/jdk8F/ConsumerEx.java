package com.java.collectionsPrac.jdk8F;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** JDK8 has predefined FUNCTIONAL INTERFACES -
 * 1. Consumer<> - Consumer<Class> name = () -> {} - ConsumeEx example of consumer
 * 2. Predicate<> - Predicate<Object> obj1 = (value) -> condition;
 * **/
public class ConsumerEx {
    public static void main(String[] args) {
        List<Students> list = new ArrayList<Students>();
        list.add(new Students("student1", 22, 69.36, "SST456"));
        list.add(new Students("student2", 21, 79.86, "SST457"));
        list.add(new Students("student3", 22, 89.16, "SST458"));
        list.add(new Students("student4", 23, 63.66, "SST459"));
        list.add(new Students("student5", 20, 85.93, "SST460"));

        // consumer - functional interface that only accepts on arg
        Consumer<Students> record1 = (s) -> System.out.println(s.getName()+" : "+s.getId());
        list.forEach(record1);

        Consumer<Students> record2 = (s) ->  s.setPercentage(s.getPercentage()*1.70);
        list.forEach(record2);
        System.out.println("percentage increase: ");
        list.forEach(System.out::println);
    }
}
