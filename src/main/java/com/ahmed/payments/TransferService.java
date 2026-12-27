package com.ahmed.payments;

public class TransferService {

    public void transfer(Account from, Account to, long cents) {
        if (from == to) {
            throw new IllegalArgumentException("Cannot transfer to the same account");
        }
        from.withdraw(cents);
        to.deposit(cents);
    }
}