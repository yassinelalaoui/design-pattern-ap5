package org.sid.metier;

public final class Account {
    private final long code;
    private double balance;

    public Account(long code, double balance) {
        this.code = code;
        this.balance = balance;
    }

    public long getCode() {
        return code;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Compte{code=" + code + ", solde=" + balance + '}';
    }
}
