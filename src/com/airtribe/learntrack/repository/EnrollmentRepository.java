package com.airtribe.learntrack.repository;
import com.airtribe.learntrack.entity.Enrollment;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public void add(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public Enrollment findById(String studentId, String courseId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudent().getStudentId().equals(studentId)
                    && enrollment.getCourse().getCourseId().equals(courseId)) {
                return enrollment;
            }
        }
        return null;
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

}
