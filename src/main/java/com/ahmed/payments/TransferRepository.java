package com.ahmed.payments;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
    boolean existsByIdempotencyKey(String idempotencyKey);

    List<Transfer> findByFlaggedTrue();
}