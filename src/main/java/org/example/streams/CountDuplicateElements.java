package org.example.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountDuplicateElements {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("apple", "banana", "apple", "orange", "banana", "grape", "banana");

        //count all elements
        Map<String, Long> elementCount = names.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("element count: " + elementCount);

        //filter duplicates only
        Map<String, Long> duplicates = elementCount.entrySet()
                .stream().filter(entry -> entry.getValue() > 1)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        System.out.println("duplicates: " + duplicates);

    }
}
