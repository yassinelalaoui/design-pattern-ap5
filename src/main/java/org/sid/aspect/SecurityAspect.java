package org.sid.aspect;

import java.util.Scanner;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.sid.io.ConsoleInput;

@Aspect
public class SecurityAspect {
    @Around("execution(* org.sid.Application.start(..))")
    public Object authenticate(ProceedingJoinPoint joinPoint) throws Throwable {
        Scanner scanner = ConsoleInput.scanner();
        System.out.print("Nom d'utilisateur : ");
        String username = scanner.next();
        System.out.print("Mot de passe : ");
        String password = scanner.next();

        if ("admin".equals(username) && "1234".equals(password)) {
            return joinPoint.proceed();
        }

        throw new SecurityException("Accès refusé : identifiants invalides.");
    }
}
