package com.kaif.sms;

import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        for(Student s: students) {
            if(s.getRollNumber() == student.getRollNumber()) {
                System.out.println("Rol number already exists");
            return;
            }
        }
        students.add(student);
        System.out.println("Student Added Successfully");
    }
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("Student List is Empty");
            return;
        }
        for (Student student : students) {
            System.out.println("---------------------");
            System.out.println("Roll No : " + student.getRollNumber());
            System.out.println("Name : " + student.getName());
            System.out.println("Branch : " + student.getBranch());
            System.out.println("Semester : " + student.getSemester());
            System.out.println("CGPA : " + student.getCgpa());
        }
    }
        public void searchStudent(int rollNumber) {
            for (Student student : students) {
                if (student.getRollNumber() == rollNumber) {
                    System.out.println("Student Found Successfully");
                    System.out.println("Roll No : " + student.getRollNumber());
                    System.out.println("Name : " + student.getName());
                    System.out.println("Branch : " + student.getBranch());
                    System.out.println("Semester : " + student.getSemester());
                    System.out.println("CGPA : " + student.getCgpa());
                    return;
                }
            }
            System.out.println("Student Not Found");
        }
        public void deleteStudent(int rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                students.remove(student);
                System.out.println("Student Deleted Successfully");
                return;
            }
        }
            System.out.println("Student Not Found");
        }
    }
