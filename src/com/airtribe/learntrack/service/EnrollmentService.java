package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.EnrollmentRepository;

import java.util.List;

public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public void add(Student student, Course course) {
        Enrollment enrollment =
                new Enrollment(student, course, EnrollmentStatus.ACTIVE);
        enrollmentRepository.add(enrollment);
    }

    public void add(Enrollment enrollment) {
        enrollmentRepository.add(enrollment);
    }

    public void updateStatus(String studentId, String courseId, EnrollmentStatus status) {
        Enrollment enrollment = enrollmentRepository.findById(studentId, courseId);
        if (enrollment == null) {
            throw new EntityNotFoundException(
                    "Enrollment not found for student " + studentId +
                            " and course " + courseId
            );
        }
        enrollment.setStatus(status);
    }

    public void deactivate(String studentId, String courseId) {
        updateStatus(studentId, courseId, EnrollmentStatus.CANCELLED);
    }

    public Enrollment search(String studentId, String courseId) {
        return enrollmentRepository.findById(studentId, courseId);
    }

    public List<Enrollment> search() {
        return enrollmentRepository.findAll();
    }
}
