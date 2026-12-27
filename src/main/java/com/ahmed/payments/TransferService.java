package com.ahmed.payments;

public class TransferService {
    private static final long SUSPICIOUS_AMOUNT_IN_CENTS = 100_000;

    public void transfer(Account from, Account to, long cents) {
        if (from == to) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        from.withdraw(cents);
        to.deposit(cents);
    }

    public boolean isSuspicious(long cents) {
        return cents >= SUSPICIOUS_AMOUNT_IN_CENTS;
    }
}