package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class MainMenuHandler {

    private final Scanner scanner;
    private final StudentMenuHandler studentMenu;
    private final CourseMenuHandler courseMenu;
    private final EnrollmentMenuHandler enrollmentMenu;

    public MainMenuHandler(
            Scanner scanner,
            StudentService studentService,
            CourseService courseService,
            EnrollmentService enrollmentService
    ) {
        this.scanner = scanner;
        this.studentMenu = new StudentMenuHandler(scanner, studentService);
        this.courseMenu = new CourseMenuHandler(scanner, courseService);
        this.enrollmentMenu =
                new EnrollmentMenuHandler(scanner, studentService, courseService, enrollmentService);
    }

    public void start() {

        boolean running = true;

        while (running) {
            try {
                System.out.println(AppConstants.MAIN_MENU_TITLE);
                System.out.println("1. Student Menu");
                System.out.println("2. Course Menu");
                System.out.println("3. Enrollment Menu");
                System.out.println("0. Exit");

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case MenuOptions.STUDENT_MENU -> studentMenu.handle();
                    case MenuOptions.COURSE_MENU -> courseMenu.handle();
                    case MenuOptions.ENROLLMENT_MENU -> enrollmentMenu.handle();
                    case MenuOptions.EXIT -> running = false;
                    default -> System.out.println(AppConstants.INVALID_CHOICE);
                }

            } catch (NumberFormatException e) {
                System.out.println(AppConstants.ENTER_VALID_NUMBER);
            } catch (EntityNotFoundException | InvalidInputException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Application exited safely.");
    }
}
