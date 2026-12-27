package com.ahmed.payments;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transfers")
public class Transfer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String idempotencyKey;
    private long fromId;
    private long toId;
    private long cents;

    protected Transfer() {
    }

    public Transfer(String idempotencyKey, long fromId, long toId, long cents) {
        this.idempotencyKey = idempotencyKey;
        this.fromId = fromId;
        this.toId = toId;
        this.cents = cents;
    }
}