package com.ahmed.payments;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TransferServiceTest {

    private final TransferService service = new TransferService();

    @Test
    void transferMovesMoney() {
        Account ahmed = new Account("Ahmed");
        Account sara = new Account("Sara");
        ahmed.deposit(1000);

        service.transfer(ahmed, sara, 300);

        assertEquals(700, ahmed.getBalanceInCents());
        assertEquals(300, sara.getBalanceInCents());
    }

    @Test
    void failedTransferChangesNothing() {
        Account ahmed = new Account("Ahmed");
        Account sara = new Account("Sara");
        ahmed.deposit(100);

        assertThrows(IllegalStateException.class, () -> service.transfer(ahmed, sara, 500));

        assertEquals(100, ahmed.getBalanceInCents());
        assertEquals(0, sara.getBalanceInCents());
    }

    @Test
    void cannotTransferToSameAccount() {
        Account ahmed = new Account("Ahmed");
        ahmed.deposit(100);

        assertThrows(IllegalArgumentException.class, () -> service.transfer(ahmed, ahmed, 50));
    }
}