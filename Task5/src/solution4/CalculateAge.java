package solution4;

import java.time.*;
import java.util.Scanner;

public class CalculateAge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Input birth date
        System.out.print("Enter your birthdate (yyyy-mm-dd): ");
        String input = sc.nextLine();

        // Step 2: Convert string to LocalDate
        LocalDate birthDate = LocalDate.parse(input);

        // Step 3: Get current date
        LocalDate currentDate = LocalDate.now();

        // Step 4: Calculate difference
        Period age = Period.between(birthDate, currentDate);

        // Step 5: Display result
        System.out.println("Your age is: " + age.getYears() + " years, "
                + age.getMonths() + " months, and " + age.getDays() + " days.");
    }
}

