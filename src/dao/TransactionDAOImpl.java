package dao;

import database.DatabaseManager;
import model.Transaction;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAOImpl implements ITransactionDAO {

    private final DatabaseManager dbManager;

    public TransactionDAOImpl(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }

    @Override
    public void logTransaction(int accId, Integer targetAccId, String type,
                               BigDecimal amount, String description, LocalDateTime timestamp) throws SQLException {
        String sql = "INSERT INTO [Transaction](transac_type, amount, description, created_at, acc_id, target_acc_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, type);
            ps.setBigDecimal(2, amount);
            ps.setString(3, description);
            ps.setTimestamp(4, Timestamp.valueOf(timestamp));
            ps.setInt(5, accId);
            if (targetAccId != null) ps.setInt(6, targetAccId);
            else ps.setNull(6, Types.INTEGER);

            ps.executeUpdate();
        }
    }

    @Override
    public List<Transaction> fetchTransactionsByDate(int accId, String fromDate, String toDate) throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM [Transaction] WHERE acc_id = ? AND created_at BETWEEN ? AND ? ORDER BY created_at DESC";

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime fromDateTime = LocalDateTime.parse(fromDate + " 00:00:00", formatter);
        LocalDateTime toDateTime   = LocalDateTime.parse(toDate + " 23:59:59", formatter);

        try (Connection conn = dbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accId);
            ps.setTimestamp(2, Timestamp.valueOf(fromDateTime));
            ps.setTimestamp(3, Timestamp.valueOf(toDateTime));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Timestamp createdAt = rs.getTimestamp("created_at");

                    Transaction t = new Transaction(
                            rs.getInt("transac_id"),
                            rs.getString("transac_type"),
                            rs.getBigDecimal("amount"),
                            rs.getString("description"),
                            rs.getInt("acc_id"),
                            rs.getObject("target_acc_id") != null ? rs.getInt("target_acc_id") : null,
                            createdAt
                    );
                    transactions.add(t);
                }
            }
        }
        return transactions;
    }
}
