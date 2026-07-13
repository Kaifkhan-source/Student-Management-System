package com.kaif.sms;

public class Student {
    //fields
    private int rollNumber;
    private String name;
    private String branch;
    private int semester;
    private double cgpa;

    public Student(int rollNumber, String name, String branch, int semester, double cgpa) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
        this.cgpa = cgpa;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public int getSemester() {
        return semester;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }
}