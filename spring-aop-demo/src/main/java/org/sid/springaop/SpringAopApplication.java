package org.sid.springaop;

import org.sid.springaop.security.SecurityContext;
import org.sid.springaop.service.Metier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.aop.support.AopUtils;

@Configuration
@ComponentScan(basePackages = "org.sid.springaop")
@EnableAspectJAutoProxy(proxyTargetClass = false)
public class SpringAopApplication {
    public static void main(String[] args) {
        String profile = args.length > 0 ? args[0] : "annotation";
        String requestedRole = args.length > 1 ? args[1] : "user";
        String username = "intrus".equals(requestedRole) ? "intrus" : "root";
        String password = "intrus".equals(requestedRole) ? "incorrect" : "1234";
        String[] roles = "admin".equals(requestedRole)
                ? new String[]{"USER", "ADMIN"}
                : new String[]{"USER"};

        try {
            SecurityContext.authenticate(username, password, roles);
            try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext()) {
                context.getEnvironment().setActiveProfiles(profile);
                context.register(SpringAopApplication.class);
                context.refresh();

                Metier metier = context.getBean(Metier.class);
                System.out.println("Objet injecté : " + metier.getClass().getName());
                System.out.println("Proxy Spring AOP : " + AopUtils.isAopProxy(metier));
                invoke("process", metier::process);
                invoke("compute", () -> System.out.println("Résultat : " + metier.compute()));
            }
        } catch (SecurityException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void invoke(String operation, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException exception) {
            System.out.println("Accès refusé à " + operation + " : " + exception.getMessage());
        }
    }
}
