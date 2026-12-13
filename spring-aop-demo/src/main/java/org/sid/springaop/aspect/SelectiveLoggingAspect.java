package org.sid.springaop.aspect;

import java.util.logging.Logger;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Profile("annotation")
@Order(2)
public class SelectiveLoggingAspect {
    private static final Logger LOGGER = Logger.getLogger(SelectiveLoggingAspect.class.getName());

    @Around("@annotation(log)")
    public Object logMarkedMethod(ProceedingJoinPoint joinPoint, Log log) throws Throwable {
        long startedAt = System.currentTimeMillis();
        LOGGER.info(() -> "Avant " + joinPoint.getSignature());
        try {
            Object result = joinPoint.proceed();
            LOGGER.info(() -> "Après " + joinPoint.getSignature());
            return result;
        } catch (Throwable exception) {
            LOGGER.warning(() -> "Exception dans " + joinPoint.getSignature() + " : " + exception.getMessage());
            throw exception;
        } finally {
            LOGGER.info(() -> "Durée " + joinPoint.getSignature() + " : "
                    + (System.currentTimeMillis() - startedAt) + " ms");
        }
    }
}
