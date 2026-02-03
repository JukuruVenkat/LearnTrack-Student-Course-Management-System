package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class EnrollmentMenuHandler {

    private final Scanner scanner;
    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;

    public EnrollmentMenuHandler(
            Scanner scanner,
            StudentService studentService,
            CourseService courseService,
            EnrollmentService enrollmentService
    ) {
        this.scanner = scanner;
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
    }

    public void handle() {

        System.out.println(AppConstants.ENROLLMENT_MENU_TITLE);
        System.out.println("1. Enroll Student");
        System.out.println("2. Cancel Enrollment");
        System.out.println("3. View All Enrollments");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {

            case MenuOptions.ENROLL_STUDENT -> {
                System.out.print("Student ID: ");
                String studentId = scanner.nextLine();

                System.out.print("Course ID: ");
                String courseId = scanner.nextLine();

                enrollmentService.add(
                        studentService.search(studentId),
                        courseService.search(courseId)
                );

                System.out.println("Enrollment successful.");
            }

            case MenuOptions.CANCEL_ENROLLMENT -> {
                System.out.print("Student ID: ");
                String studentId = scanner.nextLine();

                System.out.print("Course ID: ");
                String courseId = scanner.nextLine();

                enrollmentService.deactivate(studentId, courseId);
                System.out.println("Enrollment cancelled.");
            }

            case MenuOptions.VIEW_ALL_ENROLLMENTS -> {
                if (enrollmentService.search().isEmpty()) {
                System.out.println("No enrollments to display.");
                }else {
                    for (Enrollment enrollment : enrollmentService.search()) {
                        System.out.println(
                                enrollment.getStudent().getStudentId() + " | " +
                                        enrollment.getCourse().getCourseId() + " | " +
                                        enrollment.getStatus()
                        );
                    }
                }
            }

            default ->
                    System.out.println(AppConstants.INVALID_CHOICE);
        }
    }
}
