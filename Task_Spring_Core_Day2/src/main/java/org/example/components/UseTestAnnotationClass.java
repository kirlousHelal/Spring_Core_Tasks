package org.example.components;

import lombok.Getter;
import org.example.CreateAnnotation.UseTestAnnotation;
import org.springframework.beans.factory.annotation.Autowired;

@UseTestAnnotation
public class UseTestAnnotationClass {
    @Getter
    private final TestAnnotationClass testAnnotationClass;

    @Autowired
    public UseTestAnnotationClass(TestAnnotationClass testAnnotationClass) {
        this.testAnnotationClass = testAnnotationClass;
    }

    public void doUseTest()
    {
        IO.println("Hello I am Use Test Annotation");
        testAnnotationClass.doTest();
    }
}
