package org.sid.aspect;

import java.io.IOException;
import java.util.Arrays;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class LoggingAspect {
    private static final Logger LOGGER = Logger.getLogger(LoggingAspect.class.getName());

    static {
        try {
            FileHandler fileHandler = new FileHandler("ap5.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            LOGGER.addHandler(fileHandler);
            LOGGER.setUseParentHandlers(false);
        } catch (IOException exception) {
            LOGGER.log(Level.WARNING, "Impossible d'ouvrir ap5.log; journalisation console active.", exception);
        }
    }

    @Pointcut("execution(* org.sid.metier..*(..))")
    public void allBusinessMethods() {
    }

    @Pointcut("initialization(org.sid.metier.BankServiceImpl.new(..))")
    public void bankServiceInitialization() {
    }

    @After("bankServiceInitialization()")
    public void logBankServiceInitialization(JoinPoint joinPoint) {
        LOGGER.info(() -> "Initialisation terminée : " + joinPoint.getSignature());
    }

    @Around("allBusinessMethods()")
    public Object logCall(ProceedingJoinPoint joinPoint) throws Throwable {
        long startedAt = System.nanoTime();
        LOGGER.info(() -> "Entrée : " + joinPoint.getSignature()
                + " | arguments=" + Arrays.deepToString(joinPoint.getArgs()));
        try {
            Object result = joinPoint.proceed();
            LOGGER.info(() -> "Sortie : " + joinPoint.getSignature());
            return result;
        } catch (Throwable exception) {
            LOGGER.log(Level.SEVERE, "Échec : " + joinPoint.getSignature(), exception);
            throw exception;
        } finally {
            long elapsedMillis = (System.nanoTime() - startedAt) / 1_000_000L;
            LOGGER.info(() -> "Durée : " + joinPoint.getSignature() + " = " + elapsedMillis + " ms");
        }
    }
}
