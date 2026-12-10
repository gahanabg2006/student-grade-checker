package com.student;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentGradeCheckerTest {

    StudentGradeChecker checker =
        new StudentGradeChecker();

    @Test
    void testPassResult() {
        assertEquals("Pass", checker.checkResult(75));
    }

    @Test
    void testFailResult() {
        assertEquals("Fail", checker.checkResult(25));
    }

    @Test
    void testGradeA() {
        assertEquals("A", checker.calculateGrade(95));
    }

    @Test
    void testGradeB() {
        assertEquals("B", checker.calculateGrade(80));
    }

    @Test
    void testInvalidMarks() {
        assertThrows(
            IllegalArgumentException.class,
            () -> checker.checkResult(120)
        );
    }
}
