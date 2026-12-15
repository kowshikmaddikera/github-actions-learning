
package com.example;

public class Main {
    public static void main(String[] args) {

        System.out.println("Starting Student Management Application");

        Student student = new Student();

        int total = student.calculateTotal(10, 20);

        System.out.println("Student Name: " + student.getStudentName());
        System.out.println("Total Marks: " + total);

        System.out.println("Application execution completed!");
    }
}
