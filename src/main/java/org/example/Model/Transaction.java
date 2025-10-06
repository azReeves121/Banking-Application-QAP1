package org.example.Model;


import java.time.Instant;

public record Transaction(String type, double amount, Instant at, String note) {
    public Transaction {
        if (type == null || type.isBlank()) throw new IllegalArgumentException("type required");
        if (amount < 0) throw new IllegalArgumentException("amount must be >= 0");
        if (at == null) throw new IllegalArgumentException("timestamp required");
        // note may be null/blank
    }
    @Override
    public String toString() {
        return "Transaction{" + type + ", amount=" + amount + ", at=" + at + (note != null ? ", note=" + note : "") + "}";
    }
}
