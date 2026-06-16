package services;

import dao.IAccountDAO;
import dao.ICustomerDAO;
import dao.ITransactionDAO;
import model.Account;
import model.Customer;
import model.Transaction;
import security.PasswordHasher;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UserService implements IUserService {

    private static final Logger LOGGER = Logger.getLogger(UserService.class.getName());
    
    private final ICustomerDAO customerDAO;
    private final IAccountDAO accountDAO;
    private final ITransactionDAO transactionDAO;

    public UserService(ICustomerDAO customerDAO, IAccountDAO accountDAO, ITransactionDAO transactionDAO) {
        this.customerDAO = customerDAO;
        this.accountDAO = accountDAO;
        this.transactionDAO = transactionDAO;
    }

    @Override
    public Customer loginUser(String email, String password) {
        try {
            Customer customer = customerDAO.getCustomerByEmail(email);
            if (customer != null && PasswordHasher.checkPassword(password, customer.getPassword())) {
                return customer;
            }
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error during user login", e);
        }
        return null;
    }

    @Override
    public boolean deposit(Customer customer, BigDecimal amount) {
        validateCustomer(customer);
        validateAmount(amount);

        Account acc = customer.getAccount();
        BigDecimal newBalance = acc.getBalance().add(amount);
        try {
            if (!accountDAO.updateBalance(acc.getAccountNumber(), newBalance)) return false;

            acc.deposit(amount);
            transactionDAO.logTransaction(acc.getAccId(), null, "DEPOSIT", amount, "Deposit to account", LocalDateTime.now());
            return true;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error during deposit operation", e);
            return false;
        }
    }

    @Override
    public boolean withdraw(Customer customer, BigDecimal amount) {
        validateCustomer(customer);
        validateAmount(amount);

        Account acc = customer.getAccount();
        if (acc.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        BigDecimal newBalance = acc.getBalance().subtract(amount);
        try {
            if (!accountDAO.updateBalance(acc.getAccountNumber(), newBalance)) return false;

            acc.withdraw(amount);
            transactionDAO.logTransaction(acc.getAccId(), null, "WITHDRAW", amount, "Withdrawal from account", LocalDateTime.now());
            return true;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error during withdrawal operation", e);
            return false;
        }
    }

    @Override
    public boolean transfer(Customer sender, String receiverAccNo, BigDecimal amount) {
        validateCustomer(sender);
        validateAmount(amount);

        try {
            Customer receiver = customerDAO.getCustomerByAccountNumber(receiverAccNo);
            if (receiver == null) {
                throw new IllegalArgumentException("Receiver account does not exist");
            }

            Account senderAcc = sender.getAccount();
            Account receiverAcc = receiver.getAccount();
            if (senderAcc.getBalance().compareTo(amount) < 0) {
                throw new IllegalArgumentException("Insufficient balance");
            }

            BigDecimal newSenderBalance = senderAcc.getBalance().subtract(amount);
            BigDecimal newReceiverBalance = receiverAcc.getBalance().add(amount);

            if (!accountDAO.updateBalanceTransfer(senderAcc.getAccountNumber(), newSenderBalance,
                    receiverAcc.getAccountNumber(), newReceiverBalance)) {
                return false;
            }

            senderAcc.withdraw(amount);
            receiverAcc.deposit(amount);

            LocalDateTime now = LocalDateTime.now();
            transactionDAO.logTransaction(senderAcc.getAccId(), receiverAcc.getAccId(), "TRANSFER", amount,
                    "Transferred to " + receiverAcc.getAccountNumber(), now);
            transactionDAO.logTransaction(receiverAcc.getAccId(), senderAcc.getAccId(), "TRANSFER", amount,
                    "Received from " + senderAcc.getAccountNumber(), now);

            return true;
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error during money transfer", e);
            return false;
        }
    }

    @Override
    public List<Transaction> getTransactionsByDate(Customer customer, String fromDate, String toDate) {
        validateCustomer(customer);
        if (fromDate == null || toDate == null || fromDate.isEmpty() || toDate.isEmpty()) {
            throw new IllegalArgumentException("Invalid date range");
        }
        try {
            return transactionDAO.fetchTransactionsByDate(customer.getAccount().getAccId(), fromDate, toDate);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error fetching transactions by date", e);
            return Collections.emptyList();
        }
    }

    private void validateCustomer(Customer customer) {
        if (customer == null || customer.getAccount() == null) {
            throw new IllegalStateException("Customer account not loaded");
        }
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }

    @Override
    public boolean registerCustomer(Customer customer) {
        if (customer == null) return false;
        try {
            return customerDAO.registerCustomer(customer);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error during customer registration", e);
            return false;
        }
    }

    @Override
    public Customer getCustomerByAccountNumber(String accNo) {
        try {
            return customerDAO.getCustomerByAccountNumber(accNo);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error retrieving customer by account number", e);
            return null;
        }
    }
}