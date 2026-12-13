package org.sid.metier;

public final class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(long accountCode, double requested, double available) {
        super("Solde insuffisant pour le compte " + accountCode
                + " (demandé : " + requested + ", disponible : " + available + ")");
    }
}
