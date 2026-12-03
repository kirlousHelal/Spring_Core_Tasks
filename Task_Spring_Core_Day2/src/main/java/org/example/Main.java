import org.example.components.TestAnnotationClass;
import org.example.components.UseTestAnnotationClass;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

void main() {

    var context = new AnnotationConfigApplicationContext("org.example");
//    StudentController studentController = context.getBean(StudentController.class);
//    studentController.pay();
//
//
//    IO.println("---------------------------------------------");
//    SomeClass someClass = context.getBean(SomeClass.class);
//    IO.println(someClass.getName());
//    IO.println("---------------------------------------------");
//    someClass.executeAll();


    var testAnnotationClass = context.getBean(TestAnnotationClass.class);
    IO.println(testAnnotationClass);
    testAnnotationClass.doTest();

    IO.println("--------------------------------");

    var useTestAnnotationClass = context.getBean(UseTestAnnotationClass.class);
    IO.println(useTestAnnotationClass);
    useTestAnnotationClass.doUseTest();
}
