package org.example.service;

import lombok.Getter;
import org.example.config.AppConfig;
import org.example.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Getter
    private final StudentRepository studentRepository;


    @Autowired
    public StudentService( StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

   public void logic()
    {
        IO.println("Hello I am Service");
        studentRepository.connectDb();
    }


}
