package services;

import model.Customer;
import model.Transaction;

import java.util.List;

public interface IReportService {
    List<Transaction> getTransactions(Customer customer, String fromDate, String toDate);
}
