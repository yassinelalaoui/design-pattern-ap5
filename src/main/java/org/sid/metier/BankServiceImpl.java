package org.sid.metier;

import java.util.HashMap;
import java.util.Map;

public final class BankServiceImpl implements BankService {
    private final Map<Long, Account> accounts = new HashMap<>();

    @Override
    public void addAccount(Account account) {
        accounts.put(account.getCode(), account);
    }

    @Override
    public void deposit(long accountCode, double amount) {
        Account account = find(accountCode);
        account.setBalance(account.getBalance() + amount);
    }

    @Override
    public void withdraw(long accountCode, double amount) {
        Account account = find(accountCode);
        account.setBalance(account.getBalance() - amount);
    }

    @Override
    public Account find(long accountCode) {
        Account account = accounts.get(accountCode);
        if (account == null) {
            throw new IllegalArgumentException("Compte introuvable : " + accountCode);
        }
        return account;
    }
}
