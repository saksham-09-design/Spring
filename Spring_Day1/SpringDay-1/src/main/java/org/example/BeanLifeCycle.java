package org.example;

public class BeanLifeCycle {
    public void initializeBean(){
        System.out.println("Bean Initialized");
    }

    public void showBean(){
        System.out.println("Hi I am a Bean");
    }

    public void destroyBean(){
        System.out.println("Bean Destroyed");
    }

}
