package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

public class Student extends Person{

    private String studentId;
    private String batchId;

    public Student(String firstName, String lastName, String batchId) {
        super(firstName, lastName);
        this.studentId = IdGenerator.generateStudentId();
        this.batchId = batchId;
    }

    public Student(String firstName, String lastName) {
        super(firstName, lastName);
        this.studentId = IdGenerator.generateStudentId();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " | Batch: " + batchId;
    }
}
