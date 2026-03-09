package com.student.management;

public class Student {

    private String studentId;
    private String name;
    private int age;
    private double grade;
    private String contact;

    public Student(String studentId, String name, int age, double grade, String contact) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.contact = contact;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getGrade() {
        return grade;
    }

    public String getContact() {
        return contact;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if(age > 0)
            this.age = age;
        else
            System.out.println("Invalid Age");
    }

    public void setGrade(double grade) {
        if(grade >=0 && grade <=100)
            this.grade = grade;
        else
            System.out.println("Invalid Grade");
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void displayStudent() {

        System.out.printf("%-10s %-15s %-5d %-8.2f %-20s\n",
                studentId, name, age, grade, contact);
    }
}