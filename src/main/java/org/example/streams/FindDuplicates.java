package org.example.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicates {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("apple", "banana", "apple", "orange", "banana", "grape", "banana");

        //Find Duplicates (Only the Strings That Appear More Than Once) | Start
        Set<String> duplicates = names.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
        System.out.println("duplicates: " + duplicates);
        //Find Duplicates (Only the Strings That Appear More Than Once) | End

        //Remove Duplicates (Keep Only Unique Strings) | Start
        /*
         * collect(Collectors.toList()) method available since Java 8.
         * Returns a mutable list (i.e., you can modify it afterward).
         */
        List<String> distinctData = names.stream().distinct().collect(Collectors.toList());
        System.out.println("Unique strings data: " + distinctData);

        /*
         * Uses the toList() method introduced in Java 16.
         * It is more concise and readable.
         * Returns an immutable copy of the list (from Java 16 onwards, the list may be unmodifiable).
         */
        List<String> distinct = names.stream().distinct().toList();
        System.out.println("Unique strings: " + distinct);
        //Remove Duplicates (Keep Only Unique Strings) | End
    }
}
