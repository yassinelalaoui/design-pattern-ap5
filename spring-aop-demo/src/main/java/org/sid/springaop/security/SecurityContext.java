package org.sid.springaop.security;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class SecurityContext {
    private static String username;
    private static Set<String> roles = Collections.emptySet();

    private SecurityContext() {
    }

    public static void authenticate(String candidate, String password, String... grantedRoles) {
        if (!"root".equals(candidate) || !"1234".equals(password)) {
            throw new SecurityException("Authentification refusée.");
        }
        username = candidate;
        roles = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(grantedRoles)));
    }

    public static boolean hasRole(String role) {
        return roles.contains(role);
    }

    public static String currentUser() {
        return username;
    }
}
