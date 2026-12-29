package com.scd.result;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class ResultCalculatorTest {

    @ParameterizedTest
    @CsvSource({
        "100, A, PASS", "80, A, PASS", "79.9, B, PASS", "70, B, PASS",
        "60, C, PASS", "50, D, PASS", "49.9, F, FAIL", "0, F, FAIL"
    })
    void calculatesGradeAndStatus(double marks, String grade, String status) {
        assertEquals(grade, ResultCalculator.grade(marks));
        assertEquals(status, ResultCalculator.status(marks));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "A", "Ali123", "@Sara"})
    void rejectsInvalidNames(String name) {
        assertThrows(IllegalArgumentException.class,
                () -> ResultCalculator.validateName(name));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"-1", "101", "abc", "NaN", "Infinity"})
    void rejectsInvalidMarks(String marks) {
        assertThrows(IllegalArgumentException.class,
                () -> ResultCalculator.parseMarks(marks));
    }

    @ParameterizedTest
    @CsvSource({"'  Ali Khan  ', Ali Khan", "Anne-Marie, Anne-Marie"})
    void acceptsValidNames(String input, String expected) {
        assertEquals(expected, ResultCalculator.validateName(input));
    }
}
