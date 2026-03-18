package com.yurii.pavlenko;

/**
 * Represents a student's profile with encapsulated age management.
 */
public class StudentProfile {
    private int studentAge;

    /**
     * Constructor to initialize the student's age.
     */
    public StudentProfile(int age) {
        this.studentAge = age;
    }

    /**
     * Returns the current age of the student.
     */
    public int getStudentAge() {
        return studentAge;
    }

    /**
     * Updates the student's age to a new value.
     */
    public void setStudentAge(int newAge) {
        this.studentAge = newAge;
    }
}