package com.airtribe.learntrack;

import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.ui.MainMenuHandler;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // repositories
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        EnrollmentRepository enrollmentRepo = new EnrollmentRepository();

        // services
        StudentService studentService = new StudentService(studentRepo);
        CourseService courseService = new CourseService(courseRepo);
        EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepo);

        Scanner scanner = new Scanner(System.in);

        MainMenuHandler menuHandler =
                new MainMenuHandler(scanner, studentService, courseService, enrollmentService);

        menuHandler.start();

        scanner.close();
    }
}
