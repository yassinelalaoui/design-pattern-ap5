package org.sid.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class ShortCircuitAspect {
    @Around("execution(* org.sid.around.ShortCircuitApplication.main(..))")
    public Object aroundWithoutProceed(ProceedingJoinPoint joinPoint) {
        System.out.println("[AspectJ @Around sans proceed] avant");
        System.out.println("[AspectJ @Around sans proceed] après");
        return null;
    }
}
