package org.sid.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.sid.metier.Account;
import org.sid.metier.BankServiceImpl;
import org.sid.metier.InsufficientBalanceException;

@Aspect
public class WithdrawalGuardAspect {
    @Around("execution(* org.sid.metier.BankServiceImpl.withdraw(..)) && args(accountCode, amount)")
    public Object checkBalance(ProceedingJoinPoint joinPoint, long accountCode, double amount) throws Throwable {
        BankServiceImpl bank = (BankServiceImpl) joinPoint.getTarget();
        Account account = bank.find(accountCode);

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException(accountCode, amount, account.getBalance());
        }

        return joinPoint.proceed(new Object[]{accountCode, amount});
    }
}
