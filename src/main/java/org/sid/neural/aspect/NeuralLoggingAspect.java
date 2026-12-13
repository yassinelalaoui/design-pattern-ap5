package org.sid.neural.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public final class NeuralLoggingAspect {
    @Around("execution(* org.sid.neural..*(..)) && !within(org.sid.neural.aspect..*)")
    public Object logMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long startedAt = System.nanoTime();
        String signature = joinPoint.getSignature().toShortString();
        System.out.println("[Journal] début " + signature);
        try {
            return joinPoint.proceed();
        } catch (Throwable failure) {
            System.out.println("[Journal] exception " + signature + " : " + failure.getClass().getSimpleName());
            throw failure;
        } finally {
            long elapsedMillis = (System.nanoTime() - startedAt) / 1_000_000;
            System.out.println("[Journal] fin " + signature + " (" + elapsedMillis + " ms)");
        }
    }
}
