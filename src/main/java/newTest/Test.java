package newTest;

import newTest.Aspects.FirstAnnotation;
import org.springframework.stereotype.Component;

@Component
public class Test {
    private String name = "TextNew";
    private int groupe = 2;
    private String nameUser = "Alex";
    @FirstAnnotation
    public void PrintName() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println(name);
        printGroupe();
    }
    @FirstAnnotation
    public void printGroupe() throws InterruptedException {
        Thread.sleep(3000);
        System.out.println(groupe);
        printNameUser();
    }
    @FirstAnnotation
    public void printNameUser() throws InterruptedException {
        Thread.sleep(1000);
        System.out.println(nameUser);
    }

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public int getGroupe() {return groupe;}

    public void setGroupe(int groupe) {this.groupe = groupe;}

    public String getNameUser() {return nameUser;}

    public void setNameUser(String nameUser) {this.nameUser = nameUser;}
}
