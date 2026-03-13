package com.karat;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CoursePair {

    public static Map<String, List<String>> findPairs(List<String[]> enr){
        //1 group by student using stream
        Map<String, Set<String>> courses = enr.stream().
                collect(Collectors.groupingBy
                        (entry -> entry[0], Collectors.mapping(entry -> entry[1],
                                Collectors.toSet())));

        //2 sort student IDs
        List<String> students =courses.keySet().stream()
                .sorted(Comparator.comparingInt(Integer::parseInt))
                .toList();

        //3 generate all student pairs and shared course
        return IntStream.range(0, students.size())
                .boxed().flatMap(i->
                        IntStream.range(i+1, students.size())
                                .mapToObj(j->{
                                    String s1= students.get(i);
                                    String s2= students.get(j);

                                    //intersection using stream
                                    List<String> shared = courses.get(s1).stream()
                                            .filter(courses.get(s2)::contains)
                                            .sorted()
                                            .toList();
                                    return  new AbstractMap.SimpleEntry<>(s1+","+s2,shared);
                                }))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
