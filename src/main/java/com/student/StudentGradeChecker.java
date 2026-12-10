
package com.student;

public class StudentGradeChecker {

    public String checkResult(int marks) {

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100"
            );
        }

        if (marks >= 40) {
            return "Pass";
        }

        return "Fail";
    }

    public String calculateGrade(int marks) {

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Invalid marks"
            );
        }

        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 40) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {

        StudentGradeChecker checker =
            new StudentGradeChecker();

        int marks = 85;

        System.out.println("Student Marks: " + marks);
        System.out.println(
            "Result: " + checker.checkResult(marks)
        );
        System.out.println(
            "Grade: " + checker.calculateGrade(marks)
        );
    }
}
