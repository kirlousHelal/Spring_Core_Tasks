package org.example.Repository;

import org.springframework.beans.factory.BeanNameAware;

public class StudentRepository implements BeanNameAware {

    private  String beanName;

    public StudentRepository()
    {

    }

    @Override
    public void setBeanName(String name) {
        beanName = name;
    }

    public String getBeanName() {
        return beanName;
    }
}
