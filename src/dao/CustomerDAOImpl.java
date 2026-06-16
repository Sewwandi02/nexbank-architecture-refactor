package dao;

import database.DatabaseManager;
import model.Account;
import model.Customer;
import security.PasswordHasher;

import java.math.BigDecimal;
import java.sql.*;

public class CustomerDAOImpl implements ICustomerDAO {

    private final DatabaseManager dbManager;
    private final IAccountDAO accountDAO;

    public CustomerDAOImpl(DatabaseManager dbManager, IAccountDAO accountDAO) {
        this.dbManager = dbManager;
        this.accountDAO = accountDAO;
    }

    @Override
    public Customer getCustomerByEmail(String email) throws SQLException {
        Customer customer = null;
        String sql = "SELECT u.user_id, u.full_name, u.email, u.user_name, u.role, u.nic, u.address, u.password " +
                "FROM [User] u JOIN Customer c ON u.user_id = c.user_id " +
                "WHERE u.email = ?";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int userId = rs.getInt("user_id");
                    Account acc = accountDAO.getPrimaryAccountByCustomerId(userId);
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
            }
        }
        return customer;
    }

    @Override
    public Customer getCustomerByAccountNumber(String accNo) throws SQLException {
        Customer customer = null;
        String sql = "SELECT u.user_id, u.full_name, u.email, u.user_name, u.role, u.nic, u.address, u.password, " +
                "a.acc_id, a.acc_no, a.acc_type, a.balance, a.status, a.created_at " +
                "FROM [User] u " +
                "JOIN Customer c ON u.user_id = c.user_id " +
                "JOIN Account a ON c.user_id = a.customer_id " +
                "WHERE a.acc_no = ?";
        try (Connection conn = dbManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, accNo);
            try (ResultSet rs = ps.executeQuery()) {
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
            }
        }
        return customer;
    }

    @Override
    public boolean registerCustomer(Customer customer) throws SQLException {
        if (customer.getAccount().getAccountNumber() == null) {
            customer.getAccount().setAccountNumber("ACC" + System.currentTimeMillis());
        }
        if (customer.getAccount().getAccountType() == null) customer.getAccount().setAccountType("SAVINGS");
        if (customer.getAccount().getBalance() == null) customer.getAccount().setBalance(BigDecimal.ZERO);
        if (customer.getAccount().getStatus() == null) customer.getAccount().setStatus("ACTIVE");

        String userSql = "INSERT INTO [User](nic, full_name, email, user_name, password, address, role) VALUES (?, ?, ?, ?, ?, ?, ?)";
        String customerSql = "INSERT INTO Customer(user_id) VALUES (?)";
        String accountSql = "INSERT INTO Account(customer_id, acc_no, acc_type, balance, status, created_at) VALUES (?, ?, ?, ?, ?, ?)";

        // Hash password before saving
        String hashedPassword = PasswordHasher.hashPassword(customer.getPassword());

        try (Connection conn = dbManager.getConnection()) {
            conn.setAutoCommit(false);
            try {
                int userId;
                try (PreparedStatement psUser = conn.prepareStatement(userSql, Statement.RETURN_GENERATED_KEYS)) {
                    psUser.setString(1, customer.getNic());
                    psUser.setString(2, customer.getFullName());
                    psUser.setString(3, customer.getEmail());
                    psUser.setString(4, customer.getUsername());
                    psUser.setString(5, hashedPassword);
                    psUser.setString(6, customer.getAddress());
                    psUser.setString(7, customer.getRole());
                    psUser.executeUpdate();

                    try (ResultSet rs = psUser.getGeneratedKeys()) {
                        if (!rs.next()) throw new SQLException("Failed to retrieve generated user ID.");
                        userId = rs.getInt(1);
                    }
                }

                try (PreparedStatement psCustomer = conn.prepareStatement(customerSql)) {
                    psCustomer.setInt(1, userId);
                    psCustomer.executeUpdate();
                }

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
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}
