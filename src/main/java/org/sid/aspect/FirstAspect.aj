package org.sid.aspect;

public aspect FirstAspect {
    pointcut applicationMain(): execution(* org.sid.Application.main(..));

    before(): applicationMain() {
        System.out.println("[AspectJ natif] avant main");
    }

    after(): applicationMain() {
        System.out.println("[AspectJ natif] après main");
    }
}
