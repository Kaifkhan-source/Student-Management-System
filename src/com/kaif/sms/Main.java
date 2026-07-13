package com.kaif.sms;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        while (true) {
            System.out.println("==== Student Management System");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.println("Enter your choice");
            int choice = sc.nextInt();
            switch (choice) {
                case 1: {
                    System.out.println("Enter roll number: ");
                    int rollNumber = sc.nextInt();
                    if (rollNumber <= 0) {
                        System.out.println("Invalid roll number");
                        System.out.println();
                        continue;
                    }
                    sc.nextLine();
                    System.out.println("Enter name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter Branch: ");
                    String branch = sc.nextLine();
                    System.out.println("Enter Semester: ");
                    int semester = sc.nextInt();
                    System.out.println("Enter Cgpa: ");
                    double cgpa = sc.nextDouble();
                    Student student = new Student(rollNumber, name, branch, semester, cgpa);
                    manager.addStudent(student);
                    manager.viewAllStudents();
                    System.out.println();
                    break;
                }
                case 2:
                    manager.viewAllStudents();
                    break;
                case 3: {
                    System.out.println("Enter Roll Number: ");
                    int rollNumber = sc.nextInt();
                    manager.searchStudent(rollNumber);
                    break;
                }
                case 4: {
                    System.out.println("Enter Roll Number: ");
                    int rollNumber = sc.nextInt();
                    manager.deleteStudent(rollNumber);
                    manager.viewAllStudents();
                    break;
                }
                case 5:
                    System.out.println("Exiting... Thank you for using Student Management System!");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
