package solution1;

import java.util.*;
import java.util.stream.*;

public class UpperCaseExample {
    public static void main(String[] args) {
        // Step 1: Create a Stream of strings
        Stream<String> names = Stream.of("aBc", "d", "ef");

        // Step 2: Convert each name to uppercase using map()
        List<String> upperCaseNames = names
                .map(String::toUpperCase)   // Convert each element to uppercase
                .collect(Collectors.toList()); // Collect into a list

        // Step 3: Print the result
        System.out.println("Uppercase List: " + upperCaseNames);
    }
}

