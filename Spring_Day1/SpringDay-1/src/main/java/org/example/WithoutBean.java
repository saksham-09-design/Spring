package org.example;

import org.springframework.stereotype.Component;

@Component(value="withoutBean")
public class WithoutBean {
    public void displayWithoutBean(){
        System.out.println("Hi I am without Bean!");
    }
}
