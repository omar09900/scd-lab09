package com.scd.result;

import java.util.Scanner;
import java.util.function.Function;

/** Console entry point of the SCD Student Result System. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        System.out.println("=== SCD Student Result System ===");
        System.out.println("Type 'exit' at any prompt to close.");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                String name = ask(scanner, "\nStudent name: ", ResultCalculator::validateName);
                if (name == null) {
                    break;
                }
                Double marks = ask(scanner, "Marks (0-100): ", ResultCalculator::parseMarks);
                if (marks == null) {
                    break;
                }
                System.out.println("\nName  : " + name);
                System.out.println("Marks : " + marks);
                System.out.println("Grade : " + ResultCalculator.grade(marks));
                System.out.println("Result: " + ResultCalculator.status(marks));
            }
        }
    }

    /** Repeats the prompt until the input is valid. Returns null on exit or end of input. */
    private static <T> T ask(Scanner scanner, String prompt, Function<String, T> parser) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return null;
            }
            String line = scanner.nextLine();
            if (line.trim().equalsIgnoreCase("exit")) {
                return null;
            }
            try {
                return parser.apply(line);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
