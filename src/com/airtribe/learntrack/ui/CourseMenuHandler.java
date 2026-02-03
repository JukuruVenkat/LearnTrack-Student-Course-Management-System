package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.service.CourseService;

import java.util.Scanner;

public class CourseMenuHandler {

    private final Scanner scanner;
    private final CourseService courseService;

    public CourseMenuHandler(Scanner scanner, CourseService courseService) {
        this.scanner = scanner;
        this.courseService = courseService;
    }

    public void handle() {

        System.out.println(AppConstants.COURSE_MENU_TITLE);
        System.out.println("1. Add Course");
        System.out.println("2. Search Course");
        System.out.println("3. Deactivate Course");
        System.out.println("4. View All Courses");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {

            case MenuOptions.ADD_COURSE -> {
                System.out.print("Course ID: ");
                String courseId = scanner.nextLine();

                System.out.print("Course Name: ");
                String courseName = scanner.nextLine();

                Course course = new Course(courseId, courseName, CourseStatus.ACTIVE);
                courseService.add(course);

                System.out.println("Course added successfully.");
            }

            case MenuOptions.SEARCH_COURSE -> {
                System.out.print("Course ID: ");
                String courseId = scanner.nextLine();

                Course course = courseService.search(courseId);
                System.out.println(
                        course.getCourseId() + " | " +
                                course.getCourseName() + " | " +
                                course.getStatus()
                );
            }

            case MenuOptions.DEACTIVATE_COURSE -> {
                System.out.print("Course ID: ");
                String courseId = scanner.nextLine();

                courseService.deactivate(courseId);
                System.out.println("Course deactivated.");
            }

            case MenuOptions.VIEW_ALL_COURSES -> {
                if (courseService.search().isEmpty()) {
                    System.out.println("No courses to display.");
                } else {
                    for (Course course : courseService.search()) {
                        System.out.println(
                                course.getCourseId() + " | " +
                                        course.getCourseName() + " | " +
                                        course.getStatus()
                        );
                    }
                }
            }

            default ->
                    System.out.println(AppConstants.INVALID_CHOICE);
        }
    }
}
