package dao;

import model.Transaction;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public interface ITransactionDAO {
    void logTransaction(int accId, Integer targetAccId, String type,
                        BigDecimal amount, String description, LocalDateTime timestamp) throws SQLException;
    List<Transaction> fetchTransactionsByDate(int accId, String fromDate, String toDate) throws SQLException;
}
