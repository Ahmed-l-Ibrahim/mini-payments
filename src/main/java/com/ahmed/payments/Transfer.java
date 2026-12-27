package com.ahmed.payments;

import org.hibernate.annotations.ColumnDefault;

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
    @ColumnDefault("false")
    private boolean flagged;

    protected Transfer() {
    }

    public Transfer(String idempotencyKey, long fromId, long toId, long cents, boolean flagged) {
        this.idempotencyKey = idempotencyKey;
        this.fromId = fromId;
        this.toId = toId;
        this.cents = cents;
        this.flagged = flagged;
    }

    public Long getId() {
        return id;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public long getFromId() {
        return fromId;
    }

    public long getToId() {
        return toId;
    }

    public long getCents() {
        return cents;
    }

    public boolean isFlagged() {
        return flagged;
    }
}