package org.sid.neural.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.sid.neural.security.RequireRole;
import org.sid.neural.security.SecurityContext;

@Aspect
public final class NeuralSecurityAspect {
    @Before("@annotation(requireRole)")
    public void checkAccess(RequireRole requireRole) {
        if (!SecurityContext.hasRole(requireRole.value())) {
            throw new SecurityException("Accès réservé au rôle " + requireRole.value() + ".");
        }
    }
}
