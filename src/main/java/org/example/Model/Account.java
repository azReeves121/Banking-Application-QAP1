package org.example.Model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Account {
    private final String id;        // immutable ID
    private final String ownerName; // immutable owner
    private double balance;         // guarded by service methods
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(String id, String ownerName) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id required");
        if (ownerName == null || ownerName.isBlank()) throw new IllegalArgumentException("owner required");
        this.id = id;
        this.ownerName = ownerName;
        this.balance = 0.0;
    }

    public String getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    public void addToBalance(double amount) { this.balance += amount; }

    public void addTransaction(Transaction tx) {
        Objects.requireNonNull(tx, "transaction");
        transactions.add(tx);
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }
    @Override
    public String toString() {
        return "Account{id='" + id + "', owner='" + ownerName + "', balance=" + balance + "}";
    }
}
