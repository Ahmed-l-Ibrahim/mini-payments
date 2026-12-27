package com.ahmed.payments;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "accounts")
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String owner;
    private long balanceInCents;

    protected Account() {
    }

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

    public Long getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public long getBalanceInCents() {
        return balanceInCents;
    }
}