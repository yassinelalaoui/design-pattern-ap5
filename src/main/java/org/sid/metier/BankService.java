package org.sid.metier;

public interface BankService {
    void addAccount(Account account);

    void deposit(long accountCode, double amount);

    void withdraw(long accountCode, double amount);

    Account find(long accountCode);
}
