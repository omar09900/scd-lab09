package com.scd.result;

/** Validates student data and calculates the result. */
public final class ResultCalculator {

    private static final double PASS_MARKS = 50;

    private ResultCalculator() {
    }

    public static String validateName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name is required.");
        }
        String trimmed = name.trim();
        if (trimmed.length() < 2 || trimmed.length() > 50
                || !trimmed.matches("\\p{L}[\\p{L} .'-]*")) {
            throw new IllegalArgumentException(
                    "Name must be 2-50 characters: letters, spaces, . ' or -");
        }
        return trimmed;
    }

    public static double parseMarks(String input) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException("Marks are required.");
        }
        try {
            return validateMarks(Double.parseDouble(input.trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Marks must be a number.", e);
        }
    }

    public static String grade(double marks) {
        validateMarks(marks);
        if (marks >= 80) {
            return "A";
        }
        if (marks >= 70) {
            return "B";
        }
        if (marks >= 60) {
            return "C";
        }
        return marks >= PASS_MARKS ? "D" : "F";
    }

    public static String status(double marks) {
        return validateMarks(marks) >= PASS_MARKS ? "PASS" : "FAIL";
    }

    private static double validateMarks(double marks) {
        if (Double.isNaN(marks) || marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        return marks;
    }
}
