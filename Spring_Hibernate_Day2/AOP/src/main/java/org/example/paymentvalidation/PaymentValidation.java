package org.example.paymentvalidation;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class PaymentValidation {

    @Pointcut("execution(void org.example.paymentops.PaymentOps.doPayment())")
    public void one(){}

    @After("one()")
    public void paymentValidation(){
        System.out.println("Payment Validation in process.");
    }
}
