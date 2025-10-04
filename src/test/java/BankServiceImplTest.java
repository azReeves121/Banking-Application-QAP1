package org.example.test;

import org.example.Exception.AccountNotFoundException;
import org.example.Exception.InsufficientFundsException;
import org.example.Service.BankService;
import org.example.Service.BankServiceImpl;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class BankServiceImplTest {

    private BankService bank;
    private String a, b;

    @BeforeEach
    void setUp() {
        bank = new BankServiceImpl();
        a = bank.createAccount("Alice");
        b = bank.createAccount("Bob");
    }

    @Test
    void depositAndBalance_positiveScenario() {
        bank.deposit(a, 150.0);
        bank.deposit(a, 50.0);
        assertEquals(200.0, bank.getBalance(a), 0.0001, "Balance should reflect deposits");
        assertFalse(bank.getTransactions(a).isEmpty(), "Transactions should be recorded");
    }

    @Test
    void withdraw_negativeScenario_insufficientFunds() {
        bank.deposit(a, 40.0);
        InsufficientFundsException ex = assertThrows(InsufficientFundsException.class,
                () -> bank.withdraw(a, 100.0));
        assertTrue(ex.getMessage().contains("Insufficient funds"));
    }

    @Test
    void transfer_updatesBothAccounts() {
        bank.deposit(a, 300.0);
        bank.transfer(a, b, 120.0);
        assertAll(
                () -> assertEquals(180.0, bank.getBalance(a), 0.0001),
                () -> assertEquals(120.0, bank.getBalance(b), 0.0001)
        );
    }

    @Test
    void unknownAccount_throwsNotFound() {
        assertThrows(AccountNotFoundException.class, () -> bank.getBalance("nope"));
    }

    @Test
    void invalidInputs_throwIllegalArgument() {
        assertThrows(IllegalArgumentException.class, () -> bank.createAccount(" "));
        assertThrows(IllegalArgumentException.class, () -> bank.deposit(a, 0));
        assertThrows(IllegalArgumentException.class, () -> bank.transfer(a, a, 10));
    }
}
