package com.ahmed.payments;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
class RaceConditionTest {

    @Autowired
    private AccountController controller;
    @Autowired
    private JdbcTemplate jdbc;

    private long ahmed;
    private long sara;

    @Test
    void onlyOnePaymentGoesThrough() throws Exception {
        ahmed = controller.create("Ahmed");
        sara = controller.create("Sara");
        controller.deposit(ahmed, 1000);

        ExecutorService pool = Executors.newFixedThreadPool(10);
        CountDownLatch start = new CountDownLatch(1);
        AtomicInteger successes = new AtomicInteger();

        for (int i = 0; i < 10; i++) {
            pool.submit(() -> {
                start.await();
                controller.transfer(UUID.randomUUID().toString(), ahmed, sara, 1000);
                successes.incrementAndGet();
                return null;
            });
        }

        start.countDown();
        pool.shutdown();
        pool.awaitTermination(30, TimeUnit.SECONDS);

        assertEquals(1, successes.get());
    }

    @AfterEach
    void cleanUp() {
        jdbc.update("DELETE FROM transfers WHERE from_id = ?", ahmed);
        jdbc.update("DELETE FROM accounts WHERE id IN (?, ?)", ahmed, sara);
    }
}