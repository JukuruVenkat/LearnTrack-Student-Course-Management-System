package com.airtribe.learntrack.util;

public class IdGenerator {

    private static int studentCounter = 1000;
    private static int courseCounter = 500;

    private IdGenerator() {
        // private constructor to prevent object creation
    }

    public static String generateStudentId() {
        studentCounter++;
        return "STU-" + studentCounter;
    }

    public static String generateCourseId() {
        courseCounter++;
        return "CRS-" + courseCounter;
    }
}
