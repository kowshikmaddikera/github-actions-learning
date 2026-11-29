package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void shouldCalculateTotal() {

        Student student = new Student();

        int result = student.calculateTotal(10, 20);

        assertEquals(30, result);
    }

    @Test
    void shouldReturnStudentName() {

        Student student = new Student();

        String result = student.getStudentName();

        assertEquals("Kowshik reddy m", result);
    }
}
