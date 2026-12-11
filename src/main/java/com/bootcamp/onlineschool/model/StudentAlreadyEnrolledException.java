package com.bootcamp.onlineschool.model;

public class StudentAlreadyEnrolledException extends Exception {
    public StudentAlreadyEnrolledException(String studentName , String courseName) {
        super("Student with Name " + studentName + " is already enrolled in course " + courseName);
    }
}
