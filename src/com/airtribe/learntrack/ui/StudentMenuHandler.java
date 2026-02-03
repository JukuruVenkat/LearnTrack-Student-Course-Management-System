package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class StudentMenuHandler {

    private final Scanner scanner;
    private final StudentService studentService;

    public StudentMenuHandler(Scanner scanner, StudentService studentService) {
        this.scanner = scanner;
        this.studentService = studentService;
    }

    public void handle() {

        System.out.println(AppConstants.STUDENT_MENU_TITLE);
        System.out.println("1. Add Student");
        System.out.println("2. Search Student");
        System.out.println("3. Deactivate Student");
        System.out.println("4. View All Students");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {

            case MenuOptions.ADD_STUDENT -> {
                System.out.print("First Name: ");
                String firstName = scanner.nextLine();

                System.out.print("Last Name: ");
                String lastName = scanner.nextLine();

                System.out.print("Batch ID: ");
                String batchId = scanner.nextLine();

                Student student = new Student(firstName, lastName, batchId);
                studentService.add(student);

                System.out.println("Student added with ID: " + student.getStudentId());
            }

            case MenuOptions.SEARCH_STUDENT -> {
                System.out.print("Student ID: ");
                String id = scanner.nextLine();

                Student student = studentService.search(id);
                System.out.println(student.getStudentId() + " | " + student.getDisplayName());
            }

            case MenuOptions.DEACTIVATE_STUDENT -> {
                System.out.print("Student ID: ");
                studentService.deactivate(scanner.nextLine());
                System.out.println("Student deactivated.");
            }

            case MenuOptions.VIEW_ALL_STUDENTS -> {
                if (studentService.search().isEmpty()) {
                    System.out.println("No students to display.");
                } else {
                    studentService.search().forEach(s ->
                            System.out.println(
                                    s.getStudentId() + " | " + s.getDisplayName()
                            )
                    );
                }
            }
            default -> System.out.println(AppConstants.INVALID_CHOICE);
        }
    }
}
