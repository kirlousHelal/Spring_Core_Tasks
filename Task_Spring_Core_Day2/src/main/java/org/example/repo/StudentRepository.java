package org.example.repo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

@Repository(value = "repo1")
@Primary
public class StudentRepository {

    public StudentRepository()
    {

    }

    public void connectDb()
    {
        IO.println("Hello I am Repo");
    }
}
