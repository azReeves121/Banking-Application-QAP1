package org.example.Exception;



public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String id, double requested, double available) {
        super("Insufficient funds in " + id + " (requested " + requested + ", available " + available + ")");
    }
}
