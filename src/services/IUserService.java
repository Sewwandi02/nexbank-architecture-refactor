package services;

import model.Customer;
import model.Transaction;

import java.math.BigDecimal;
import java.util.List;

public interface IUserService {
    Customer loginUser(String email, String password);
    boolean deposit(Customer customer, BigDecimal amount);
    boolean withdraw(Customer customer, BigDecimal amount);
    boolean transfer(Customer sender, String receiverAccNo, BigDecimal amount);
    List<Transaction> getTransactionsByDate(Customer customer, String fromDate, String toDate);
    boolean registerCustomer(Customer customer);
    Customer getCustomerByAccountNumber(String accNo);
}
