package org.sid.aspect;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class SecondAspect {
    @Pointcut("execution(* org.sid.Application.main(..))")
    public void applicationMain() {
    }

    @Before("applicationMain()")
    public void beforeMain() {
        System.out.println("[AspectJ annoté] avant main");
    }

    @After("applicationMain()")
    public void afterMain() {
        System.out.println("[AspectJ annoté] après main");
    }
}
