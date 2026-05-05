package services;

import model.Account;
import model.Admin;
import model.Customer;
import model.Transaction;
import database.DatabaseManager;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;

public class UserService {

    private final DatabaseManager db = DatabaseManager.getInstance();

    public Customer loginUser(String email, String password) {
        if (!db.verifyPassword(email, password)) return null;
        return db.getCustomerByEmail(email);
    }

    public boolean deposit(Customer customer, BigDecimal amount) {
        validateCustomer(customer);
        validateAmount(amount);

        Account acc = customer.getAccount();
        BigDecimal newBalance = acc.getBalance().add(amount);
        if (!db.updateBalance(acc.getAccountNumber(), newBalance)) return false;

        acc.deposit(amount);
        db.logTransaction(acc.getAccId(), null, "DEPOSIT", amount, "Deposit to account", java.time.LocalDateTime.now());
        return true;
    }

    public boolean withdraw(Customer customer, BigDecimal amount) {
        validateCustomer(customer);
        validateAmount(amount);

        Account acc = customer.getAccount();
        if (acc.getBalance().compareTo(amount) < 0) throw new IllegalArgumentException("Insufficient balance");

        BigDecimal newBalance = acc.getBalance().subtract(amount);
        if (!db.updateBalance(acc.getAccountNumber(), newBalance)) return false;

        acc.withdraw(amount);
        db.logTransaction(acc.getAccId(), null, "WITHDRAW", amount, "Withdrawal from account", java.time.LocalDateTime.now());
        return true;
    }

    public boolean transfer(Customer sender, String receiverAccNo, BigDecimal amount) {
        validateCustomer(sender);
        validateAmount(amount);

        Customer receiver = db.getCustomerByAccountNumber(receiverAccNo);
        if (receiver == null) throw new IllegalArgumentException("Receiver account does not exist");

        Account senderAcc = sender.getAccount();
        Account receiverAcc = receiver.getAccount();
        if (senderAcc.getBalance().compareTo(amount) < 0) throw new IllegalArgumentException("Insufficient balance");

        BigDecimal newSenderBalance = senderAcc.getBalance().subtract(amount);
        BigDecimal newReceiverBalance = receiverAcc.getBalance().add(amount);

        if (!db.updateBalanceTransfer(senderAcc.getAccountNumber(), newSenderBalance,
                receiverAcc.getAccountNumber(), newReceiverBalance)) return false;

        senderAcc.withdraw(amount);
        receiverAcc.deposit(amount);

        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        db.logTransaction(senderAcc.getAccId(), receiverAcc.getAccId(), "TRANSFER", amount,
                "Transferred to " + receiverAcc.getAccountNumber(), now);
        db.logTransaction(receiverAcc.getAccId(), senderAcc.getAccId(), "TRANSFER", amount,
                "Received from " + senderAcc.getAccountNumber(), now);

        return true;
    }

    public List<Transaction> getTransactionsByDate(Customer customer, String fromDate, String toDate) {
        validateCustomer(customer);
        if (fromDate == null || toDate == null || fromDate.isEmpty() || toDate.isEmpty())
            throw new IllegalArgumentException("Invalid date range");
        return db.fetchTransactionsByDate(customer.getAccount().getAccId(), fromDate, toDate);
    }

    private void validateCustomer(Customer customer) {
        if (customer == null || customer.getAccount() == null)
            throw new IllegalStateException("Customer account not loaded");
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be greater than zero");
    }

    public boolean registerCustomer(Customer customer) {
        if (customer == null) return false;
        // Delegate to DatabaseManager to insert user and account into DB
        return db.registerUser(customer);
    }

//    public Admin loginAdmin(String username, String password) {
//        return db.loginAdmin(username, password); // now handles validation
//    }

    // in UserService.java
    public Customer getCustomerByAccountNumber(String accNo) {
        return DatabaseManager.getInstance().getCustomerByAccountNumber(accNo);
    }
}