package controller;

import model.Account;
import model.Admin;
import model.Customer;
import services.UserService;
import view.AdminDashboardView;
import view.CustomerDashboardView;
import view.LoginView;

import javax.swing.*;
import java.math.BigDecimal;

public class LoginController {

    private LoginView view;
    private UserService service;
    private String userType; // "CUSTOMER" or "ADMIN"

    public LoginController(LoginView view, String userType) {
        this.view = view;
        this.service = new UserService();
        this.userType = userType;

// Register / Sign Up button
        view.registerBtn.addActionListener(e -> {
            // Collect fields from the registration panel
            String name = view.regNameField.getText().trim();
            String nic = view.regNicField.getText().trim();
            String email = view.regEmailField.getText().trim();
            String username = view.regUserField.getText().trim();
            String address = view.regAddressField.getText().trim();
            String accNo = view.regAccNoField.getText().trim();
            String password = new String(view.regPassField.getPassword()).trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || accNo.isEmpty() || nic.isEmpty() || username.isEmpty() || address.isEmpty()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Please fill in all required fields");
                return;
            }

            Customer customer = new Customer();
            customer.setFullName(name);
            customer.setNic(nic);
            customer.setEmail(email);
            customer.setUsername(username);
            customer.setAddress(address);
            customer.setPassword(password);
            customer.setRole("CUSTOMER");
            // Account
            customer.setAccount(new Account());

            boolean success = service.registerCustomer(customer);

            if (success) {
                JOptionPane.showMessageDialog(view.getFrame(), "Registration successful!");
                view.cardLayout.show(view.mainContainer, "LOGIN"); // Switch to login panel
            } else {
                JOptionPane.showMessageDialog(view.getFrame(), "Registration failed. Try again.");
            }
        });

        // Login button
        view.loginBtn.addActionListener(e -> {
            String email = view.loginEmailField.getText().trim();
            String pass = new String(view.loginPassField.getPassword()).trim();

            if (email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Please fill all fields");
                return;
            }

            if (userType.equals("CUSTOMER")) {
                // Customer login via DB
                Customer customer = service.loginUser(email, pass);
                if (customer != null) {
                    CustomerDashboardView dashboardView = new CustomerDashboardView();
                    new CustomerDashboardController(dashboardView, customer);
                    view.getFrame().dispose();
                } else {
                    JOptionPane.showMessageDialog(view.getFrame(), "Invalid email or password");
                }
            } else if (userType.equals("ADMIN")) {
                // Hardcoded admin login
                String hardcodedEmail = "admin@nexbank.com";
                String hardcodedPass = "admin123";

                if (email.equals(hardcodedEmail) && pass.equals(hardcodedPass)) {
                    Admin admin = new Admin(1, "System Admin", hardcodedEmail, "admin", "ADMIN");
                    new AdminDashboardController(admin, new AdminDashboardView());
                    view.getFrame().dispose();
                } else {
                    JOptionPane.showMessageDialog(view.getFrame(), "Invalid admin email or password");
                }
            }
        });

        view.getFrame().setVisible(true);
    }
}