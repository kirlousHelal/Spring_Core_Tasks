import org.example.Controller.StudentController;
import org.example.Repository.StudentRepository;
import org.example.Services.StudentService;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

void main() {

/// The Manual Method
    var context = new GenericApplicationContext();

    context.registerBean("repo1", StudentRepository.class, d->{
        d.setPrimary(true);
//        d.setScope("prototype");
    });
    context.registerBean("repo2", StudentRepository.class);

    context.registerBean("StudentService", StudentService.class);
    context.registerBean("StudentController", StudentController.class);


    context.refresh();

    var studentRepositoryBean1 = context.getBean(StudentRepository.class);
    var studentRepositoryBean2 = (StudentRepository)context.getBean("repo2");
    var studentServiceBean = context.getBean("StudentService");
    var studentControllerBean = context.getBean("StudentController");
    IO.println("Student Repo bean 1: "+studentRepositoryBean1);
    IO.println("Student Repo bean 2: "+studentRepositoryBean2);
    IO.println("Student Service bean: "+studentServiceBean);
    IO.println("Student Controller bean: "+studentControllerBean);
    IO.println("Bean Name: "+studentRepositoryBean1.getBeanName());
    IO.println("Bean Name: "+studentRepositoryBean2.getBeanName());


/// the Xml Method
    var context2 = new ClassPathXmlApplicationContext("beans.xml");

    var studentRepository=context2.getBean("repo1");
    IO.println(studentRepository);


///


}
