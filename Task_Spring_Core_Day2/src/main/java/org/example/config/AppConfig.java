package org.example.config;

import org.example.CreateAnnotation.TestAnnotation;
import org.example.CreateAnnotation.UseTestAnnotation;
import org.example.repo.StudentRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

import java.lang.classfile.Annotation;

@Configuration
@ComponentScan(basePackages = "org.example", includeFilters = {@ComponentScan.Filter(
        type = FilterType.ANNOTATION,
        classes = TestAnnotation.class
),@ComponentScan.Filter(
        type = FilterType.ANNOTATION,
        classes = UseTestAnnotation.class
)})

public class AppConfig {

    public static final String repo_id = "repo2";
    public static final String stdName_id = "StudentName2";

    @Bean(value = repo_id)
    StudentRepository studentRepositoryBean() {
        return new StudentRepository();
    }

    @Bean(value = stdName_id)
    public String studentName() {
        return "Kiro";
    }
}
