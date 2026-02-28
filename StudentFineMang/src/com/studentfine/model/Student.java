package com.studentfine.model;

public class Student extends User {

    private String department;

    public Student(int id, String name, String email, String password, String department) {
        super(id, name, email, password, "STUDENT");
        this.department = department;
    }

    public String getDepartment() { return department; }

    public void editProfile(String name, String email) {
        this.name = name;
        this.email = email;
    }
}