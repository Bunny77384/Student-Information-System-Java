package com.student.management;

import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {

        if(students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf("%-10s %-15s %-5s %-8s %-20s\n",
                "ID","Name","Age","Grade","Contact");

        System.out.println("------------------------------------------------------");

        for(Student s : students) {
            s.displayStudent();
        }
    }

    public Student searchStudent(String id) {

        for(Student s : students) {

            if(s.getStudentId().equalsIgnoreCase(id))
                return s;
        }

        return null;
    }

    public boolean deleteStudent(String id) {

        Student s = searchStudent(id);

        if(s != null) {
            students.remove(s);
            return true;
        }

        return false;
    }
}