package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Map;


public class App 
{
    public static void main( String[] args )
    {
        System.out.println("=========SPRING BASICS=========");
        System.out.println("\n\n=========Eager Constructor automatically called=========");
        ApplicationContext app = new ClassPathXmlApplicationContext("bean.xml");
        //We don't have to do anything it will call the constructor itself
        System.out.println("=========Lazy Initialization not get called=========");
        //We don't have to do anything it will not call the constructor itlsef

        System.out.println("\n\n==========Singleton Scope==========");
        Sparrow s1 = app.getBean("bird",Sparrow.class);
        s1.display();
        System.out.println(s1.hashCode());

        Sparrow s2 = app.getBean("bird",Sparrow.class);
        s2.display();
        System.out.println(s2.hashCode());

        System.out.println("\n\n==========Prototype Scope==========");
        Car c1 = app.getBean("car",Car.class);
        c1.setCar("Tata Harrier");
        c1.displayCar();
        System.out.println(c1.hashCode());

        Car c2 = app.getBean("car",Car.class);
        c2.setCar("BMW M4");
        c2.displayCar();
        System.out.println(c2.hashCode());

        //Creating new ApplicationContext Object

        System.out.println("\n\n==========Bean Lifecycle==========");
        System.out.println("==========Initialisation==========");
        ApplicationContext beanLife = new ClassPathXmlApplicationContext("beanTwo.xml");
        BeanLifeCycle b1 = beanLife.getBean("beanLifeCycle",BeanLifeCycle.class);
        System.out.println("==========Middle==========");
        b1.showBean();
        System.out.println("==========Closing==========");
        ((ClassPathXmlApplicationContext) beanLife).close();

        //Using Component Scan
        System.out.println("\n\n==========Calling without creating bean @Annotations==========");
        WithoutBean w1 = app.getBean("withoutBean",WithoutBean.class);
        w1.displayWithoutBean();

        //Setter Injection
        System.out.println("\n\n=========Injections=========");
        System.out.println("==========Setter Injection==========");
        SetterInjection si1 = app.getBean("setInj",SetterInjection.class);
        System.out.println("Message: "+si1.getMessage());
        System.out.println("Number: "+si1.getNum());

        //Using Setter Injection Values of Another class
        System.out.println("==========Using SetterInjection Values==========");
        UseSetterInjection usi = app.getBean("useSI",UseSetterInjection.class);
        System.out.println(usi.getSet().getMessage());
        System.out.println(usi.getSet().getNum());


        //Constructor Injection
        System.out.println("==========Constructor Injection==========");
        ConstructorInjection cij = app.getBean("conInj",ConstructorInjection.class);
        System.out.println("Message: "+cij.getVal()+" Number: "+cij.getNum());


        //using Setter Injection for Collections (List)
        ApplicationContext col = new ClassPathXmlApplicationContext("CollectionsXML.xml");
        System.out.println("\n\n==========Injection for Collections==========");
        System.out.println("==========Using Setter Injection for List Collection==========");
        Student s = col.getBean("student",Student.class);
        System.out.println("Student Names: ");
        for(String stu: s.getStuNames()){
            System.out.println("Name: "+stu);
        }

        //using Setter Injection for Collections (Set)
        System.out.println("==========Using Setter Injection for Set Collection==========");
        System.out.println("Student ID: ");
        for(Integer stu: s.getStuId()){
            System.out.println("ID: "+stu);
        }

        //using Setter Injection for Collection (Map)
        System.out.println("==========Using Setter Injection for Map Collection==========");
        System.out.println("Student Subject + Proficiency: ");
        for(Map.Entry<String,Integer> m1:s.getStuMarks().entrySet()){
            System.out.println("Subject: "+m1.getKey()+" Proficiency: "+m1.getValue());
        }

        //AutoWring
        System.out.println("\n\n==========Autowiring==========");
        System.out.println("==========Autowiring By Type==========");
        ApplicationContext aw = new ClassPathXmlApplicationContext("Autowiring.xml");
        AChild a = aw.getBean("aChild",AChild.class);
        a.getA().showA();

        System.out.println("==========Autowiring By Name==========");
        BChild b = aw.getBean("bChild",BChild.class);
        b.getbObj().showB();

        System.out.println("==========Autowiring By Constructor==========");
        DChild d = aw.getBean("dChild",DChild.class);
        d.getdObj().showD();

        System.out.println("==========Autowiring By Annotations==========");
        CChild c = aw.getBean("cChild",CChild.class);
        c.getcObj().showC();
    }
}
