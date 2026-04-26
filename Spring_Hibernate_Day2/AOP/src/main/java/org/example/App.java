package org.example;

import org.example.paymentops.PaymentOps;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext app = new ClassPathXmlApplicationContext("aop.xml");
        PaymentOps p = app.getBean("paymentOps",PaymentOps.class);
        p.doPayment();
    }
}
