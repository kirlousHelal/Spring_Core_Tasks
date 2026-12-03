package org.example.Controller;

import org.example.Services.StudentService;


public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService)
    {
        this.studentService=studentService;
    }
}
