package solution3;

import java.util.*;
import java.util.stream.*;

public class StudentsStartWithA {
    public static void main(String[] args) {
        // Step 1: Create a list of students
        List<String> students = Arrays.asList("Anu", "Ravi", "Arun", "Divya", "Asha",
                "Bala", "Kumar", "Abi", "Sneha", "Ajay");

        // Step 2: Filter names that start with 'A'
        List<String> aStudents = students.stream()
                .filter(name -> name.startsWith("A"))   // names starting with A
                .collect(Collectors.toList());

        // Step 3: Print the result
        System.out.println("Students whose names start with A: " + aStudents);
    }
}

