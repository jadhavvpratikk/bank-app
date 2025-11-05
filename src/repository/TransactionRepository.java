package repository;

import domain.Transaction;

import java.util.*;

public class TransactionRepository {
    private final Map<String, List<Transaction>> txnByAccount = new HashMap<>();

    public void add(Transaction transaction) {
        List<Transaction> list = txnByAccount.computeIfAbsent(transaction.getAccountNumber(),
                k -> new ArrayList<>());
        list.add(transaction);
    }

    public List<Transaction> findByAccount(String accountNumber) {
        return new ArrayList<>(txnByAccount.getOrDefault(accountNumber, Collections.emptyList()));
    }
}
