package controller;

import model.Admin;
import model.Customer;
import services.UserService;
import view.AdminDashboardView;
import view.WelcomeScreenView;

import java.sql.*;

public class AdminDashboardController {

    private AdminDashboardView view;
    private Admin admin;

    public AdminDashboardController(Admin admin, AdminDashboardView view) {
        this.admin = admin;
        this.view = view;

        // Load stats from DB
        loadStats();

        // Back button
        view.backBtn.addActionListener(e -> {
            view.getFrame().dispose();
            new WelcomeScreenView();
        });

        // Search customer by account number
        view.searchBtn.addActionListener(e -> {
            String accNo = view.searchField.getText().trim();
            if (accNo.isEmpty()) {
                view.resultArea.setText("Please enter an account number.");
            } else {
                searchCustomerByAccount(accNo);
            }
        });

        view.getFrame().setVisible(true);
    }

    // database methods...
    private void loadStats() {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:sqlserver://localhost;databaseName=bank_db;integratedSecurity=true")) {

            Statement stmt = conn.createStatement();

            // Total customers
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM Customer");
            if (rs.next()) view.setTotalCustomers(rs.getInt(1));

            // Active accounts
            rs = stmt.executeQuery("SELECT COUNT(*) FROM Account WHERE status='active'");
            if (rs.next()) view.setActiveAccounts(rs.getInt(1));

            // Total transactions
            rs = stmt.executeQuery("SELECT COUNT(*) FROM [Transaction]");
            if (rs.next()) view.setTotalTransactions(rs.getInt(1));

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void searchCustomerByAccount(String accNo) {
        if (accNo.isEmpty()) {
            view.resultArea.setText("Please enter an account number.");
            return;
        }

        // Use the service to fetch customer
        UserService service = new UserService();
        Customer customer = service.getCustomerByAccountNumber(accNo);

        if (customer != null && customer.getAccount() != null) {
            String info = String.format(
                    "Name: %s\nEmail: %s\nAccount No: %s\nBalance: ₹ %.2f\nStatus: %s",
                    customer.getFullName(),
                    customer.getEmail(),
                    customer.getAccount().getAccountNumber(),
                    customer.getAccount().getBalance(),
                    customer.getAccount().getStatus()
            );
            view.resultArea.setText(info);
        } else {
            view.resultArea.setText("No customer found with account number: " + accNo);
        }
    }
}