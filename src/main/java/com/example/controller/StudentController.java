package com.example.controller;

import org.springframework.web.bind.annotation.*;

import com.example.exception.InvalidInputException;
import com.example.exception.StudentNotFoundException;
import com.example.model.Student;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } 
        catch (NumberFormatException e) {
            throw new InvalidInputException("Student ID must be a number.");
        }

        if (studentId != 101) {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found.");
        }

        return new Student(101, "Rahul", "Computer Science");
    }
}