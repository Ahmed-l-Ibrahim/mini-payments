package com.ahmed.payments;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {
    private final AccountRepository accounts;
    private final TransferRepository transfers;
    private final TransferService transferService = new TransferService();

    public AccountController(AccountRepository accounts, TransferRepository transfers) {
        this.accounts = accounts;
        this.transfers = transfers;
    }

    @PostMapping("/accounts")
    public long create(@RequestParam String owner) {
        Account account = accounts.save(new Account(owner));
        return account.getId();
    }

    @GetMapping("/accounts/{id}")
    public Account get(@PathVariable long id) {
        return accounts.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Account " + id + " not found"));
    }

    @Transactional
    @PostMapping("/accounts/{id}/deposit")
    public Account deposit(@PathVariable long id, @RequestParam long cents) {
        Account account = lockAccount(id);
        account.deposit(cents);
        return account;
    }

    @Transactional
    @PostMapping("/transfers")
    public String transfer(@RequestHeader("Idempotency-Key") String key,
            @RequestParam long from, @RequestParam long to, @RequestParam long cents) {
        Account sender;
        Account receiver;
        if (from < to) {
            sender = lockAccount(from);
            receiver = lockAccount(to);
        } else {
            receiver = lockAccount(to);
            sender = lockAccount(from);
        }

        if (transfers.existsByIdempotencyKey(key)) {
            return "Transfer complete";
        }
        transferService.transfer(sender, receiver, cents);
        boolean flagged = transferService.isSuspicious(cents);
        transfers.save(new Transfer(key, from, to, cents, flagged));
        return "Transfer complete";
    }

    @GetMapping("/transfers/flagged")
    public List<Transfer> flaggedTransfers() {
        return transfers.findByFlaggedTrue();
    }

    private Account lockAccount(long id) {
        return accounts.findWithLockById(id)
                .orElseThrow(() -> new NoSuchElementException("Account " + id + " not found"));
    }
}