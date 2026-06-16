package dao;

import database.DatabaseManager;
import model.Admin;

import java.sql.*;

public class AdminDAOImpl implements IAdminDAO {

    private final DatabaseManager dbManager;

    public AdminDAOImpl(DatabaseManager dbManager) {
        this.dbManager = dbManager;
    }

    @Override
    public Admin getAdminByUsername(String username) throws SQLException {
        Admin admin = null;
        String sql = "SELECT u.user_id, u.full_name, u.email, u.user_name, u.role " +
                "FROM [User] u JOIN Admin a ON u.user_id = a.user_id WHERE u.user_name = ?";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    admin = new Admin(
                            rs.getInt("user_id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getString("user_name"),
                            rs.getString("role")
                    );
                }
            }
        }
        return admin;
    }

    public String getAdminPasswordHash(String username) throws SQLException {
        String sql = "SELECT u.password FROM [User] u JOIN Admin a ON u.user_id = a.user_id WHERE u.user_name = ?";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("password");
                }
            }
        }
        return null;
    }

    @Override
    public int getTotalCustomers() throws SQLException {
        String sql = "SELECT COUNT(*) FROM Customer";
        try (Connection conn = dbManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    @Override
    public int getActiveAccountsCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM Account WHERE status='ACTIVE'";
        try (Connection conn = dbManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    @Override
    public int getTotalTransactionsCount() throws SQLException {
        String sql = "SELECT COUNT(*) FROM [Transaction]";
        try (Connection conn = dbManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
}
