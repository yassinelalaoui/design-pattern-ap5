package org.sid.neural.security;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class SecurityContext {
    private static final ThreadLocal<Set<String>> ROLES = new ThreadLocal<>();

    private SecurityContext() { }

    public static void authenticateDemoUser(String username, String password, String... roles) {
        if (!"demo".equals(username) || !"glsid".equals(password)) {
            throw new SecurityException("Authentification refusée.");
        }
        Set<String> grantedRoles = new HashSet<>();
        Collections.addAll(grantedRoles, roles);
        ROLES.set(Collections.unmodifiableSet(grantedRoles));
    }

    public static boolean hasRole(String role) {
        Set<String> roles = ROLES.get();
        return roles != null && roles.contains(role);
    }

    public static void clear() {
        ROLES.remove();
    }
}
