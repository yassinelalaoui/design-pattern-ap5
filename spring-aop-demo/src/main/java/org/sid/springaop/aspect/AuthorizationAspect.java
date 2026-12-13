package org.sid.springaop.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.sid.springaop.security.SecurityContext;
import org.springframework.core.annotation.Order;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Profile("annotation")
@Order(1)
public class AuthorizationAspect {
    @Around("@annotation(secured)")
    public Object authorize(ProceedingJoinPoint joinPoint, SecuredByAspect secured) throws Throwable {
        for (String role : secured.roles()) {
            if (SecurityContext.hasRole(role)) {
                return joinPoint.proceed();
            }
        }
        throw new SecurityException("Rôle requis : " + String.join(" ou ", secured.roles()));
    }
}
