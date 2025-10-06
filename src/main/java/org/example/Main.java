package org.example;

import org.example.Service.BankService;
import org.example.Service.BankServiceImpl;


public class Main {
    public static void main(String[] args) {
        BankService bank = new BankServiceImpl();
        String accA = bank.createAccount("Alice");
        String accB = bank.createAccount("Bob");

        bank.deposit(accA, 200.0);
        bank.transfer(accA, accB, 50.0);

        System.out.println("Alice balance: " + bank.getBalance(accA));
        System.out.println("Bob balance: " + bank.getBalance(accB));
        System.out.println("Alice transactions: " + bank.getTransactions(accA));
        System.out.println("Bob transactions: " + bank.getTransactions(accB));

        // Optional: run built-in self-tests
        System.out.println("\nRunning self-tests...");
        BankServiceImplTest.run();
    }
}
