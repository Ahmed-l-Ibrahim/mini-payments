package com.ahmed.payments;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {
    private final Map<Long, Account> accounts = new HashMap<>();
    private long nextId = 1;
    private final TransferService transferService = new TransferService();

    @PostMapping("/accounts")
    public long create(@RequestParam String owner) {
        long id = nextId;
        accounts.put(id, new Account(owner));
        nextId++;
        return id;
    }

    @GetMapping("/accounts/{id}")
    public Account get(@PathVariable long id) {
        return findAccount(id);
    }

    @PostMapping("/accounts/{id}/deposit")
    public Account deposit(@PathVariable long id, @RequestParam long cents) {
        Account account = findAccount(id);
        account.deposit(cents);
        return account;
    }

    @PostMapping("/transfers")
    public String transfer(@RequestParam long from, @RequestParam long to, @RequestParam long cents) {
        transferService.transfer(findAccount(from), findAccount(to), cents);
        return "Transfer complete";
    }

    private Account findAccount(long id) {
        Account account = accounts.get(id);
        if (account == null) {
            throw new NoSuchElementException("Account " + id + " not found");
        }
        return account;
    }
}