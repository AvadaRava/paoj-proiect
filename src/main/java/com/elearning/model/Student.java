package com.elearning.model;

public class Student extends User implements Comparable<Student> {
    public Student(int id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() { return "STUDENT"; }

    @Override
    public int compareTo(Student other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return "Student[" + id + "]: " + name + " (" + email + ")";
    }
}