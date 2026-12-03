package org.example.components;


import lombok.Getter;
import org.example.controller.StudentController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Getter
@Component
public class SomeClass {
    private final String name;
    private final StudentController studentController;

    @Autowired
    public SomeClass(String name, StudentController studentController) {
        this.name = name;
        this.studentController = studentController;
    }

    public void executeAll() {
        IO.println("Hello I am Some Class Executing ALl");
        studentController.pay();
    }


}
