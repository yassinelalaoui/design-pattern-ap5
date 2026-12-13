package org.sid.springaop.service;

import org.sid.springaop.aspect.Log;
import org.sid.springaop.aspect.SecuredByAspect;
import org.springframework.stereotype.Service;

@Service
public class MetierImpl implements Metier {
    @Override
    @Log
    @SecuredByAspect(roles = {"USER", "ADMIN"})
    public void process() {
        System.out.println("Traitement métier exécuté.");
    }

    @Override
    @SecuredByAspect(roles = {"ADMIN"})
    public double compute() {
        System.out.println("Calcul métier exécuté.");
        return 42.0;
    }
}
