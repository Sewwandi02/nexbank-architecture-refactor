package services;

import dao.ITransactionDAO;
import model.Customer;
import model.Transaction;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ReportService implements IReportService {

    private static final Logger LOGGER = Logger.getLogger(ReportService.class.getName());
    private final ITransactionDAO transactionDAO;

    public ReportService(ITransactionDAO transactionDAO) {
        this.transactionDAO = transactionDAO;
    }

    @Override
    public List<Transaction> getTransactions(Customer customer, String fromDate, String toDate) {
        try {
            return transactionDAO.fetchTransactionsByDate(customer.getAccount().getAccId(), fromDate, toDate);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Error generating report transactions", e);
            return Collections.emptyList();
        }
    }
}