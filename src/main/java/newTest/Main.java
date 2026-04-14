package newTest;

import newTest.Aspects.FirstAnnotation;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@EnableAspectJAutoProxy
@ComponentScan
public class Main {
    @FirstAnnotation
    public static void main(String[] args) throws InterruptedException {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(Main.class);

        Test test = applicationContext.getBean(Test.class);
        test.PrintName();
        test.printGroupe();
        test.printNameUser();

    }
}
