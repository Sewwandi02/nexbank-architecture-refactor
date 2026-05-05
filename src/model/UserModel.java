package model;

import database.DatabaseManager;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class UserModel {

    private final Customer customer;

    public UserModel(Customer customer) {
        if (customer == null || customer.getAccount() == null) {
            throw new IllegalArgumentException("Customer and account must not be null");
        }
        this.customer = customer;
    }

    public Customer getCustomer() {
        return customer;
    }

    public boolean transfer(String toAccountNumber, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be greater than zero");

        Account senderAcc = customer.getAccount();
        if (senderAcc.getBalance().compareTo(amount) < 0)
            throw new IllegalArgumentException("Insufficient balance");

        Customer receiver = DatabaseManager.getInstance().getCustomerByAccountNumber(toAccountNumber);
        if (receiver == null)
            throw new IllegalArgumentException("Receiver account does not exist");

        Account receiverAcc = receiver.getAccount();
        BigDecimal newSenderBalance = senderAcc.getBalance().subtract(amount);
        BigDecimal newReceiverBalance = receiverAcc.getBalance().add(amount);

        boolean success = DatabaseManager.getInstance().updateBalanceTransfer(
                senderAcc.getAccountNumber(), newSenderBalance,
                receiverAcc.getAccountNumber(), newReceiverBalance
        );

        if (!success) return false;

        // update balances in memory
        senderAcc.withdraw(amount);
        receiverAcc.deposit(amount);

        LocalDateTime now = LocalDateTime.now();
        DatabaseManager.getInstance().logTransaction(senderAcc.getAccId(), receiverAcc.getAccId(),
                "TRANSFER", amount, "Transferred to account " + receiverAcc.getAccountNumber(), now);
        DatabaseManager.getInstance().logTransaction(receiverAcc.getAccId(), senderAcc.getAccId(),
                "TRANSFER", amount, "Received from account " + senderAcc.getAccountNumber(), now);

        return true;
    }

    public boolean deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be greater than zero");

        Account acc = customer.getAccount();
        BigDecimal newBalance = acc.getBalance().add(amount);

        boolean updated = DatabaseManager.getInstance().updateBalance(acc.getAccountNumber(), newBalance);
        if (!updated) return false;

        acc.deposit(amount);
        DatabaseManager.getInstance().logTransaction(acc.getAccId(), null,
                "DEPOSIT", amount, "Deposit to account", LocalDateTime.now());

        return true;
    }

    public boolean withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Amount must be greater than zero");

        Account acc = customer.getAccount();
        if (acc.getBalance().compareTo(amount) < 0)
            throw new IllegalArgumentException("Insufficient balance");

        BigDecimal newBalance = acc.getBalance().subtract(amount);
        boolean updated = DatabaseManager.getInstance().updateBalance(acc.getAccountNumber(), newBalance);
        if (!updated) return false;

        acc.withdraw(amount);
        DatabaseManager.getInstance().logTransaction(acc.getAccId(), null,
                "WITHDRAW", amount, "Withdrawal from account", LocalDateTime.now());

        return true;
    }
}