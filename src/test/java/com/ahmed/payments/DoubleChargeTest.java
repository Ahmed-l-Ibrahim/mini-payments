package com.ahmed.payments;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class DoubleChargeTest {

    @Autowired
    private AccountController controller;

    @Test
    void sameKeyOnlyChargesOnce() {
        long ahmed = controller.create("Ahmed");
        long sara = controller.create("Sara");
        controller.deposit(ahmed, 1000);

        controller.transfer("test-key", ahmed, sara, 300);
        controller.transfer("test-key", ahmed, sara, 300);

        assertEquals(700, controller.get(ahmed).getBalanceInCents());
        assertEquals(300, controller.get(sara).getBalanceInCents());
    }
}