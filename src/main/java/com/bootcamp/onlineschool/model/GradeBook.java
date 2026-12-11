package com.bootcamp.onlineschool.model;

public class GradeBook {
    private String courseId;
    private String studentId;
    private double grade;

    public GradeBook(String courseId, String studentId, double grade) {
        this.courseId = courseId;
        this.studentId = studentId;
        this.grade = grade;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
    
}
