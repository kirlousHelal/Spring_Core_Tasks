package org.example.controller;

import lombok.Getter;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController {

    @Getter
    private final StudentService service;

    @Autowired
    public StudentController(StudentService service) {
        this.service = service;
    }

    public void pay()
    {
        IO.println("Hello I am Controller");
        service.logic();
    }

}
