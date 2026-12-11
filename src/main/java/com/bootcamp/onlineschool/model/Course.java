package com.bootcamp.onlineschool.model;

import com.bootcamp.onlineschool.StudentRegistry;

public class Course extends StudentRegistry {
    private String courseId;
    private int credits;
    private String courseName;

    public Course(String courseId, int credits, String courseName) {
        this.courseId = courseId;
        this.credits = credits;
        this.courseName = courseName;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public int getCredits() {
        return credits;
    }


    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void enrollStudent(Student student) throws StudentAlreadyEnrolledException {
        if (findStudentById(student.getStudentId()) != null) {
            throw new StudentAlreadyEnrolledException(student.getName(), this.courseName);
        }
        addStudent(student);
    }

}
