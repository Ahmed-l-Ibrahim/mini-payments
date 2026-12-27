package com.ahmed.payments;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SuspiciousPaymentTest {

    private final TransferService service = new TransferService();

    @Test
    void justUnderTheLimitIsNotSuspicious() {
        assertFalse(service.isSuspicious(99_999));
    }

    @Test
    void exactlyTheLimitIsSuspicious() {
        assertTrue(service.isSuspicious(100_000));
    }
}