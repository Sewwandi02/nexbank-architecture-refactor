package dao;

import database.DatabaseManager;
import model.Account;

import java.math.BigDecimal;
import java.sql.*;

public class AccountDAOImpl implements IAccountDAO {

    private final DatabaseManager dbManager;

    public AccountDAOImpl(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }

    @Override
    public Account getPrimaryAccountByCustomerId(int customerId) throws SQLException {
        Account acc = null;
        String sql = "SELECT TOP 1 * FROM Account WHERE customer_id = ?";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    acc = new Account(
                            rs.getInt("acc_id"),
                            rs.getString("acc_no"),
                            rs.getString("acc_type"),
                            rs.getBigDecimal("balance"),
                            rs.getString("status"),
                            rs.getTimestamp("created_at").toLocalDateTime()
                    );
                }
            }
        }
        return acc;
    }

    @Override
    public boolean updateBalance(String accNo, BigDecimal newBalance) throws SQLException {
        String sql = "UPDATE Account SET balance = ? WHERE acc_no = ?";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, newBalance);
            ps.setString(2, accNo);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean updateBalanceTransfer(String fromAccNo, BigDecimal fromBalance,
                                         String toAccNo, BigDecimal toBalance) throws SQLException {
        String sqlFrom = "UPDATE Account SET balance = ? WHERE acc_no = ?";
        String sqlTo = "UPDATE Account SET balance = ? WHERE acc_no = ?";
        try (Connection conn = dbManager.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psFrom = conn.prepareStatement(sqlFrom);
                 PreparedStatement psTo = conn.prepareStatement(sqlTo)) {

                psFrom.setBigDecimal(1, fromBalance);
                psFrom.setString(2, fromAccNo);
                psFrom.executeUpdate();

                psTo.setBigDecimal(1, toBalance);
                psTo.setString(2, toAccNo);
                psTo.executeUpdate();

                conn.commit();
                return true;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}
