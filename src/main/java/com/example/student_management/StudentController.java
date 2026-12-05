
package com.example.student_management;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/students")
    public String getStudents() {
        return "Welcome to Student Management System!";
    }

    @GetMapping("/student")
    public Student getStudent() {
        return new Student(1, "Rahul", 21, "Java");
    }
}
