package database;

import model.Admin;
import model.Customer;
import model.Account;
import model.Transaction;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    private static DatabaseManager instance;
    private static final Object lock = new Object();
    private static final String DB_URL = "jdbc:sqlserver://localhost;databaseName=bank_db;user=user;password=Admin123;encrypt=true;trustServerCertificate=true";

    private DatabaseManager() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) instance = new DatabaseManager();
            }
        }
        return instance;
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    //admin methods...
    public Admin getAdminByUsername(String username) {
        Admin admin = null;
        String sql = "SELECT u.user_id, u.full_name, u.email, u.user_name, u.role " +
                "FROM [User] u JOIN Admin a ON u.user_id = a.user_id WHERE u.user_name = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                admin = new Admin(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("user_name"),
                        rs.getString("role")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return admin;
    }

    public boolean verifyPassword(String email, String password) {
        String sql = "SELECT password FROM [User] WHERE email = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getString("password").equals(password);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    //customer methods
    public Customer getCustomerByEmail(String email) {
        Customer customer = null;
        // Adjusted query to pull nic and address from User table, based on your recent INSERT changes
        String sql = "SELECT u.user_id, u.full_name, u.email, u.user_name, u.role, u.nic, u.address, u.password " +
                "FROM [User] u JOIN Customer c ON u.user_id = c.user_id " +
                "WHERE u.email = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int userId = rs.getInt("user_id");
                Account acc = getPrimaryAccountByCustomerId(userId);
                customer = new Customer(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("user_name"),
                        rs.getString("role"),
                        acc
                );
                customer.setNic(rs.getString("nic"));
                customer.setAddress(rs.getString("address"));
                customer.setPassword(rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customer;
    }

    public Customer getCustomerByAccountNumber(String accNo) {
        Customer customer = null;
        String sql = "SELECT u.user_id, u.full_name, u.email, u.user_name, u.role, u.nic, u.address, u.password, " +
                "a.acc_id, a.acc_no, a.acc_type, a.balance, a.status, a.created_at " +
                "FROM [User] u " +
                "JOIN Customer c ON u.user_id = c.user_id " +
                "JOIN Account a ON c.user_id = a.customer_id " +
                "WHERE a.acc_no = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accNo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Account acc = new Account(
                        rs.getInt("acc_id"),
                        rs.getString("acc_no"),
                        rs.getString("acc_type"),
                        rs.getBigDecimal("balance"),
                        rs.getString("status"),
                        rs.getTimestamp("created_at").toLocalDateTime()
                );

                customer = new Customer(
                        rs.getInt("user_id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("user_name"),
                        rs.getString("role"),
                        acc
                );
                customer.setNic(rs.getString("nic"));
                customer.setAddress(rs.getString("address"));
                customer.setPassword(rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return customer;
    }

    private Account getPrimaryAccountByCustomerId(int customerId) {
        Account acc = null;
        String sql = "SELECT TOP 1 * FROM Account WHERE customer_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();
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
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return acc;
    }

    //account methods
    public boolean updateBalance(String accNo, BigDecimal newBalance) {
        String sql = "UPDATE Account SET balance = ? WHERE acc_no = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setBigDecimal(1, newBalance);
            ps.setString(2, accNo);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateBalanceTransfer(String fromAccNo, BigDecimal fromBalance,
                                         String toAccNo, BigDecimal toBalance) {
        String sqlFrom = "UPDATE Account SET balance = ? WHERE acc_no = ?";
        String sqlTo = "UPDATE Account SET balance = ? WHERE acc_no = ?";
        try (Connection conn = getConnection()) {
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
                ex.printStackTrace();
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // transaction loggin
    public void logTransaction(int accId, Integer targetAccId, String type,
                               BigDecimal amount, String description, LocalDateTime timestamp) {
        String sql = "INSERT INTO [Transaction](transac_type, amount, description, created_at, acc_id, target_acc_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, type);
            ps.setBigDecimal(2, amount);
            ps.setString(3, description);
            ps.setTimestamp(4, java.sql.Timestamp.valueOf(timestamp));
            ps.setInt(5, accId);
            if (targetAccId != null) ps.setInt(6, targetAccId);
            else ps.setNull(6, Types.INTEGER);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    //admin stats
    public int getTotalCustomers() {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM Customer";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) total = rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public int getActiveAccountsCount() {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM Account WHERE status='ACTIVE'";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) total = rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    public int getTotalTransactionsCount() {
        int total = 0;
        String sql = "SELECT COUNT(*) FROM [Transaction]";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) total = rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }

    //transaction fetching
    public List<Transaction> fetchTransactionsByDate(int accId, String fromDate, String toDate) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM [Transaction] WHERE acc_id = ? AND created_at BETWEEN ? AND ? ORDER BY created_at DESC";

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime fromDateTime = LocalDateTime.parse(fromDate + " 00:00:00", formatter);
        LocalDateTime toDateTime   = LocalDateTime.parse(toDate + " 23:59:59", formatter);

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accId);
            ps.setTimestamp(2, Timestamp.valueOf(fromDateTime));
            ps.setTimestamp(3, Timestamp.valueOf(toDateTime));

            ResultSet rs = ps.executeQuery();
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

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return transactions;
    }

    public boolean registerUser(Customer customer) {
        if (customer.getAccount().getAccountNumber() == null) {
            customer.getAccount().setAccountNumber("ACC" + System.currentTimeMillis());
        }
        if (customer.getAccount().getAccountType() == null) customer.getAccount().setAccountType("SAVINGS");
        if (customer.getAccount().getBalance() == null) customer.getAccount().setBalance(BigDecimal.ZERO);
        if (customer.getAccount().getStatus() == null) customer.getAccount().setStatus("ACTIVE");

        String userSql = "INSERT INTO [User](nic, full_name, email, user_name, password, address, role) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String customerSql = "INSERT INTO Customer(user_id) VALUES (?)";
        String accountSql = "INSERT INTO Account(customer_id, acc_no, acc_type, balance, status, created_at) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);

            // Insert into User
            try (PreparedStatement psUser = conn.prepareStatement(userSql, Statement.RETURN_GENERATED_KEYS)) {
                psUser.setString(1, customer.getNic());
                psUser.setString(2, customer.getFullName());
                psUser.setString(3, customer.getEmail());
                psUser.setString(4, customer.getUsername());
                psUser.setString(5, customer.getPassword());
                psUser.setString(6, customer.getAddress());
                psUser.setString(7, customer.getRole());
                psUser.executeUpdate();

                ResultSet rs = psUser.getGeneratedKeys();
                if (!rs.next()) throw new SQLException("Failed to get user ID");
                int userId = rs.getInt(1);

                // Insert into Customer
                try (PreparedStatement psCustomer = conn.prepareStatement(customerSql)) {
                    psCustomer.setInt(1, userId);
                    psCustomer.executeUpdate();
                }

                // Insert Account
                try (PreparedStatement psAccount = conn.prepareStatement(accountSql)) {
                    psAccount.setInt(1, userId);
                    psAccount.setString(2, customer.getAccount().getAccountNumber());
                    psAccount.setString(3, customer.getAccount().getAccountType());
                    psAccount.setBigDecimal(4, customer.getAccount().getBalance());
                    psAccount.setString(5, customer.getAccount().getStatus());
                    psAccount.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
                    psAccount.executeUpdate();
                }

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
                return false;
            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DATABASE MANAGER
    public Admin loginAdmin(String username, String password) {
        Admin admin = null;
        String sql = "SELECT u.user_id, u.full_name, u.email, u.user_name, u.password, u.role " +
                "FROM [User] u JOIN Admin a ON u.user_id = a.user_id " +
                "WHERE u.user_name = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String dbPassword = rs.getString("password");
                if (dbPassword.equals(password)) { // password matches
                    admin = new Admin(
                            rs.getInt("user_id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getString("user_name"),
                            rs.getString("role")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return admin;
    }
}