package org.sid.aspect;

import java.util.logging.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;

/** Montre l'interception au site d'appel, distincte de l'exécution métier. */
@Aspect
public class CallSiteAspect {
    private static final Logger LOGGER = Logger.getLogger(LoggingAspect.class.getName());

    @Before("call(* org.sid.metier.BankService.deposit(..))")
    public void logDepositCall(JoinPoint joinPoint) {
        Object caller = joinPoint.getThis();
        String callerName = caller == null ? "appelant statique" : caller.getClass().getSimpleName();
        LOGGER.info(() -> "Site d'appel : " + callerName + " appelle " + joinPoint.getSignature());
    }
}
