package main.java.com.example;

// File: LambdaVarStreamsDemo.java

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class LambdaVarStreamsDemo {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

        // Filter and map using lambda with var + annotation
        List<String> processedNames = names.stream()
            .filter((var name) -> name.length() > 3)      // Annotation + var
            .map((var name) -> name.toUpperCase())         // Annotation + var
            .collect(Collectors.toList());

        processedNames.forEach(System.out::println);
    }
}
