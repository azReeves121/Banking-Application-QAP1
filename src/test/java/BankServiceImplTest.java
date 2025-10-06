package org.example.test;


import org.example.Exception.AccountNotFoundException;
import org.example.Exception.InsufficientFundsException;
import org.example.Service.BankService;
import org.example.Service.BankServiceImpl;

import java.util.concurrent.atomic.AtomicInteger;


public final class BankServiceImplTest {

    private BankServiceImplTest() {}

    private static void check(boolean condition, String name, AtomicInteger pass, AtomicInteger fail) {
        if (condition) {
            System.out.println(" PASS - " + name);
            pass.incrementAndGet();
        } else {
            System.out.println(" FAIL - " + name);
            fail.incrementAndGet();
        }
    }

    public static void run() {
        AtomicInteger pass = new AtomicInteger();
        AtomicInteger fail = new AtomicInteger();

        try {
            // Arrange
            BankService bank = new BankServiceImpl();
            String a = bank.createAccount("Alice");
            String b = bank.createAccount("Bob");

            // Positive: deposit increases balance
            bank.deposit(a, 150.0);
            bank.deposit(a, 50.0);
            check(Math.abs(bank.getBalance(a) - 200.0) < 1e-9, "deposit accumulates correctly", pass, fail);
            check(!bank.getTransactions(a).isEmpty(), "transactions recorded on deposit", pass, fail);

            // Positive: transfer moves funds between accounts
            bank.transfer(a, b, 120.0);
            check(Math.abs(bank.getBalance(a) - 80.0) < 1e-9, "transfer debits source", pass, fail);
            check(Math.abs(bank.getBalance(b) - 120.0) < 1e-9, "transfer credits target", pass, fail);

            // Negative: insufficient funds
            boolean threwInsufficient = false;
            try {
                bank.withdraw(a, 1000.0);
            } catch (InsufficientFundsException e) {
                threwInsufficient = true;
            }
            check(threwInsufficient, "withdraw throws on insufficient funds", pass, fail);

            // Negative: unknown account
            boolean threwNotFound = false;
            try {
                bank.getBalance("does-not-exist");
            } catch (AccountNotFoundException e) {
                threwNotFound = true;
            }
            check(threwNotFound, "operations throw on unknown account", pass, fail);

            // Negative: invalid inputs
            boolean threwInvalid = false;
            try {
                bank.deposit(a, 0);
            } catch (IllegalArgumentException e) {
                threwInvalid = true;
            }
            check(threwInvalid, "deposit(<=0) throws", pass, fail);

        } catch (Throwable t) {
            System.out.println(" Uncaught error in tests: " + t);
            fail.incrementAndGet();
        }

        System.out.printf("%n--- SelfTest summary: %d passed, %d failed ---\n",
                pass.get(), fail.get());
        if (fail.get() == 0) {
            System.out.println("All good ");
        }
    }
}
