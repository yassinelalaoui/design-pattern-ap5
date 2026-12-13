package org.sid.springaop.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Profile("before")
public class ExecutionBeforeAspect {
    @Before("execution(* org.sid.springaop.service..*(..))")
    public void beforeServiceMethod(JoinPoint joinPoint) {
        System.out.println("[Spring AOP before] " + joinPoint.getSignature());
    }
}
