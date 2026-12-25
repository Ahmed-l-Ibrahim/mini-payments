package com.ahmed.payments;

public class Account {
    private final String owner;
    private long balanceInCents;

    public Account(String owner) {
        this.owner = owner;
        this.balanceInCents = 0;
    }

    public void deposit(long cents) {
        if (cents <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balanceInCents += cents;
    }   
    
    public void withdraw(long cents) {
        if (cents <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (cents > balanceInCents) {
            throw new IllegalStateException("Not enough money");
        }
        balanceInCents -= cents;
    }

    public String getOwner() {
        return owner;
    }

    public long getBalanceInCents() {
        return balanceInCents;
    }
}