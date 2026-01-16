package com.cencora.aop;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AppAop {
//    @Before(value="execution(String com.cencora.aop.AppService.serve(..))")
//    public void doThisBefore(){
//        System.out.println("done Before Serving");
//    }
//    @After("execution(* com.cencora.aop.AppService.*(..))")
//    public void doThisAfter() {
//        System.out.println("done after serving");
//    }

//    @Around("execution(* com.cencora.aop.AppService.*(..))")
//    public Object doThisAround(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
//        System.out.println("done before serving");
//        Object retvalue=proceedingJoinPoint.proceed();
//        System.out.println("done after serving");
//        return retvalue;
//    }

    @AfterReturning(pointcut = "execution(String com.cencora.aop.AppService.serve(..))",returning = "retvalue")
    //The value after returning = must be a variable name (not a number or illegal sequence of characters)
    //It must match the parameter name in the advice method
    public void doThisAfterReturning(String retvalue) {
        System.out.println("Returned value = " + retvalue);
    }
}
