package com.yurii.pavlenko;

/**
 * Entry point to test the StudentProfile lifecycle.
 */
public class Solution {

    public static void main(String[] args) {
        // Instantiate the profile with an initial age
        StudentProfile profile = new StudentProfile(18);

        // Update the age using the setter
        profile.setStudentAge(20);

        // Print the result to verify the update
        System.out.println("New age: " + profile.getStudentAge());
    }
}