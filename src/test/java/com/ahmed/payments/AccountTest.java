package com.ahmed.payments;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class AccountTest {

    @Test
    void depositAddsMoney() {
        Account account = new Account("Ahmed");
        account.deposit(1050);
        assertEquals(1050, account.getBalanceInCents());
    }

    @Test
    void withdrawRemovesMoney() {
        Account account = new Account("Ahmed");
        account.deposit(1000);
        account.withdraw(400);
        assertEquals(600, account.getBalanceInCents());
    }

    @Test
    void cannotWithdrawTooMuch() {
        Account account = new Account("Ahmed");
        account.deposit(100);
        assertThrows(IllegalStateException.class, () -> account.withdraw(500));
        assertEquals(100, account.getBalanceInCents());
    }
}