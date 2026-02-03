package com.airtribe.learntrack.constants;

public final class MenuOptions {

    private MenuOptions() {
        // prevent instantiation
    }

    // Main Menu
    public static final int STUDENT_MENU = 1;
    public static final int COURSE_MENU = 2;
    public static final int ENROLLMENT_MENU = 3;
    public static final int EXIT = 0;

    // Student Menu
    public static final int ADD_STUDENT = 1;
    public static final int SEARCH_STUDENT = 2;
    public static final int DEACTIVATE_STUDENT = 3;
    public static final int VIEW_ALL_STUDENTS = 4;

    // Course Menu
    public static final int ADD_COURSE = 1;
    public static final int SEARCH_COURSE = 2;
    public static final int DEACTIVATE_COURSE = 3;
    public static final int VIEW_ALL_COURSES = 4;

    // Enrollment Menu
    public static final int ENROLL_STUDENT = 1;
    public static final int CANCEL_ENROLLMENT = 2;
    public static final int VIEW_ALL_ENROLLMENTS = 3;
}
