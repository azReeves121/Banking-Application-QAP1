package org.example.Service;



import org.example.Model.Transaction;
import java.util.List;

public interface BankService {
    String createAccount(String ownerName);
    void deposit(String accountId, double amount);
    void withdraw(String accountId, double amount);
    void transfer(String fromAccountId, String toAccountId, double amount);
    double getBalance(String accountId);
    List<Transaction> getTransactions(String accountId);
}

