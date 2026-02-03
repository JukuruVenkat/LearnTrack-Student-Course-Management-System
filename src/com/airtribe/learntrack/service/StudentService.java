package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;

import java.util.List;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void add(Student student) {
        studentRepository.add(student);
    }

    public void update(Student student) {
        // in-memory update = object reference update
        // nothing extra needed
    }

    public void deactivate(String studentId) {
        Student student = studentRepository.findById(studentId);
        if (student != null) {
            student.setBatchId(null); // simple deactivation logic
        }
    }

    public Student search(String studentId) {
        Student student = studentRepository.findById(studentId);
        if (student == null) {
            throw new EntityNotFoundException(
                    "Student not found with ID: " + studentId
            );
        }
        return student;
    }

    public List<Student> search() {
        return studentRepository.findAll();
    }
}
