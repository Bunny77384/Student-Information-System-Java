package com.student.management;

import java.util.Scanner;

public class StudentInformationSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        int choice;

        do {

            System.out.println("\n STUDENT INFORMATION SYSTEM ");
            System.out.println("1 Add Student");
            System.out.println("2 View Students");
            System.out.println("3 Search Student");
            System.out.println("4 Delete Student");
            System.out.println("5 Exit");

            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();

                    if(!ValidationUtils.validateAge(age)) {
                        System.out.println("Invalid age");
                        break;
                    }

                    System.out.print("Enter Grade: ");
                    double grade = scanner.nextDouble();
                    scanner.nextLine();

                    if(!ValidationUtils.validateGrade(grade)) {
                        System.out.println("Invalid grade");
                        break;
                    }

                    System.out.print("Enter Contact: ");
                    String contact = scanner.nextLine();

                    Student student = new Student(id,name,age,grade,contact);

                    manager.addStudent(student);

                    break;

                case 2:

                    manager.viewStudents();
                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    String sid = scanner.nextLine();

                    Student s = manager.searchStudent(sid);

                    if(s != null) {
                        System.out.println("Student Found:");
                        s.displayStudent();
                    }
                    else {
                        System.out.println("Student not found");
                    }

                    break;

                case 4:

                    System.out.print("Enter ID to delete: ");
                    String did = scanner.nextLine();

                    if(manager.deleteStudent(did))
                        System.out.println("Student deleted");
                    else
                        System.out.println("Student not found");

                    break;

            }

        } while(choice != 5);

        scanner.close();
    }
}