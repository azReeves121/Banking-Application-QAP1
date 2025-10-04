package org.example.Service;


import org.example.Exception.AccountNotFoundException;
import org.example.Exception.InsufficientFundsException;
import org.example.Model.Account;
import org.example.Model.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Instant;
import java.util.*;

public class BankServiceImpl implements BankService {
    private static final Logger log = LoggerFactory.getLogger(BankServiceImpl.class);
    private final Map<String, Account> store = new HashMap<>();

    @Override
    public String createAccount(String ownerName) {
        if (ownerName == null || ownerName.isBlank())
            throw new IllegalArgumentException("ownerName required");
        String id = UUID.randomUUID().toString();
        store.put(id, new Account(id, ownerName));
        log.debug("Created account {} for {}", id, ownerName);
        return id;
    }

    @Override
    public void deposit(String accountId, double amount) {
        Account acc = get(accountId);
        requirePositive(amount, "amount");
        acc.addToBalance(amount);
        acc.addTransaction(new Transaction("DEPOSIT", amount, Instant.now(), null));
    }

    @Override
    public void withdraw(String accountId, double amount) {
        Account acc = get(accountId);
        requirePositive(amount, "amount");
        if (acc.getBalance() < amount) {
            throw new InsufficientFundsException(accountId, amount, acc.getBalance());
        }
        acc.addToBalance(-amount);
        acc.addTransaction(new Transaction("WITHDRAW", amount, Instant.now(), null));
    }

    @Override
    public void transfer(String fromAccountId, String toAccountId, double amount) {
        if (Objects.equals(fromAccountId, toAccountId))
            throw new IllegalArgumentException("from and to must be different");
        requirePositive(amount, "amount");
        Account from = get(fromAccountId);
        Account to = get(toAccountId);

        if (from.getBalance() < amount) {
            throw new InsufficientFundsException(fromAccountId, amount, from.getBalance());
        }

        from.addToBalance(-amount);
        to.addToBalance(amount);
        Instant now = Instant.now();
        from.addTransaction(new Transaction("TRANSFER_OUT", amount, now, "to=" + to.getId()));
        to.addTransaction(new Transaction("TRANSFER_IN", amount, now, "from=" + from.getId()));
    }

    @Override
    public double getBalance(String accountId) {
        return get(accountId).getBalance();
    }

    @Override
    public List<Transaction> getTransactions(String accountId) {
        return get(accountId).getTransactions();
    }

    private Account get(String id) {
        Account acc = store.get(id);
        if (acc == null) throw new AccountNotFoundException(id);
        return acc;
    }

    private static void requirePositive(double value, String name) {
        if (value <= 0) throw new IllegalArgumentException(name + " must be > 0");
    }
}
