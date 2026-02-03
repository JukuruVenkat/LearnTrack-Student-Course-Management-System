package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.repository.CourseRepository;

import java.util.List;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public void add(Course course) {
        courseRepository.add(course);
    }

    public void update(Course course) {
        // object reference update (in-memory)
    }

    public void deactivate(String courseId) {
        Course course = courseRepository.findById(courseId);
        if (course != null) {
            course.setStatus(CourseStatus.INACTIVE);
        }
    }

    public Course search(String courseId) {
        return courseRepository.findById(courseId);
    }

    public List<Course> search() {
        return courseRepository.findAll();
    }
}
