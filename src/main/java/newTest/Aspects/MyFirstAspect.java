package newTest.Aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
public class MyFirstAspect {

    @Pointcut("@annotation(newTest.Aspects.FirstAnnotation)")
    public void startTest(){
    }


//    @Before("startTest()")
//    public void printBefore(){
//        try {
//            FileWriter test =  new FileWriter("E:\\ДЗ ТМС\\test.txt", false);
//            test.write("Start of the test "+ LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss"))+"\n");
//            test.flush();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        System.out.println("Start of the test");
//    }
//
//    @After("startTest()")
//    public void printAfter(){
//        try {
//            FileWriter test =  new FileWriter("E:\\ДЗ ТМС\\test.txt", true);
//            test.write("End of test "+ LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss")));
//
//            test.flush();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        System.out.println("End of test");
//    }

    @Around("startTest()")
    public Object timer(ProceedingJoinPoint jp) throws Throwable{
        long start = System.currentTimeMillis();
        System.out.println("Metod: " + jp.getSignature().getName()
                + ", start in " + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss")));

        try {
            FileWriter test =  new FileWriter("E:\\ДЗ ТМС\\test2.txt", true);
            test.write("Metod: " + jp.getSignature().getName() + ", start in "
                    + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss"))+"\n");
            test.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }

        Object result = jp.proceed();
        long finish = System.currentTimeMillis() - start;
        System.out.println("Metod: "+ jp.getSignature().getName() + ", finished in "
                + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss")));
        System.out.println("Metod: "+ jp.getSignature().getName() + ", worked " + finish + "ms");

        try {
            FileWriter test = new FileWriter("E:\\ДЗ ТМС\\test2.txt", true);
            test.write("Metod: "+ jp.getSignature().getName() + ", finished in "
                    + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss")) + "\n");
            test.write("Metod: "+ jp.getSignature().getName() + ", worked " + finish + "ms" + "\n");
            test.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return result;
    }


//    @Around("@annotation(FirstAnnotation)")
//        public Object timerNew(ProceedingJoinPoint jp) throws Throwable {
//        long start = System.currentTimeMillis();
//        try {
//            FileWriter test =  new FileWriter("E:\\ДЗ ТМС\\test.txt", false);
//            test.write("Start of the test "+ LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss"))+"\n");
//            test.flush();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        System.out.println("Start of the test");
//
//        Object proceed = jp.proceed();
//
//        long end = System.currentTimeMillis() - start;
//        try {
//            FileWriter test = new FileWriter("E:\\ДЗ ТМС\\test2.txt", true);
//            test.write("End of test " + LocalTime.now().format(DateTimeFormatter.ofPattern("hh:mm:ss")) + "\n");
//            test.write("the process is completed in " + end);
//            test.flush();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//        System.out.println("End of test");
//
//        return proceed;
//
//    }
}
