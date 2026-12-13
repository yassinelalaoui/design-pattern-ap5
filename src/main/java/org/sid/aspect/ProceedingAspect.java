package org.sid.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class ProceedingAspect {
    @Around("execution(* org.sid.around.ProceedingApplication.main(..))")
    public Object aroundWithProceed(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("[AspectJ @Around] avant");
        Object result = joinPoint.proceed();
        System.out.println("[AspectJ @Around] après");
        return result;
    }
}
