package com.elearning.model;

public class Enrollment {
    private int id;
    private Student student;
    private Course course;

    public Enrollment(int id, Student student, Course course) {
        this.id = id;
        this.student = student;
        this.course = course;
    }

    public int getId() { return id; }
    
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
}