package controller;

import model.Account;
import model.Admin;
import model.Customer;
import services.IUserService;
import services.IAdminService;
import services.IReportService;
import view.AdminDashboardView;
import view.CustomerDashboardView;
import view.LoginView;

import javax.swing.*;

public class LoginController {

    private final LoginView view;
    private final String userType; // "CUSTOMER" or "ADMIN"
    private final IUserService userService;
    private final IAdminService adminService;
    private final IReportService reportService;

    public LoginController(LoginView view, String userType, IUserService userService, IAdminService adminService, IReportService reportService) {
        this.view = view;
        this.userType = userType;
        this.userService = userService;
        this.adminService = adminService;
        this.reportService = reportService;

        initializeActions();
        
        view.getFrame().setVisible(true);
    }

    private void initializeActions() {
        // Register / Sign Up button
        view.addRegisterBtnListener(e -> {
            String name = view.getRegName();
            String nic = view.getRegNic();
            String email = view.getRegEmail();
            String username = view.getRegUser();
            String address = view.getRegAddress();
            String accNo = view.getRegAccNo();
            String password = view.getRegPassword();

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
            customer.setAccount(new Account());

            boolean success = userService.registerCustomer(customer);

            if (success) {
                JOptionPane.showMessageDialog(view.getFrame(), "Registration successful!");
                view.showLoginCard();
            } else {
                JOptionPane.showMessageDialog(view.getFrame(), "Registration failed. Try again.");
            }
        });

        // Login button
        view.addLoginBtnListener(e -> {
            String email = view.getLoginEmail();
            String pass = view.getLoginPassword();

            if (email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Please fill all fields");
                return;
            }

            if (userType.equals("CUSTOMER")) {
                Customer customer = userService.loginUser(email, pass);
                if (customer != null) {
                    CustomerDashboardView dashboardView = new CustomerDashboardView();
                    new CustomerDashboardController(dashboardView, customer, userService, adminService, reportService);
                    view.getFrame().dispose();
                } else {
                    JOptionPane.showMessageDialog(view.getFrame(), "Invalid email or password");
                }
            } else if (userType.equals("ADMIN")) {
                // Check if admin is database registered or fallback to hardcoded
                Admin admin = adminService.login(email, pass);
                if (admin == null) {
                    String hardcodedEmail = "admin@nexbank.com";
                    String hardcodedPass = "admin123";
                    if (email.equals(hardcodedEmail) && pass.equals(hardcodedPass)) {
                        admin = new Admin(1, "System Admin", hardcodedEmail, "admin", "ADMIN");
                    }
                }
                
                if (admin != null) {
                    AdminDashboardView dashboardView = new AdminDashboardView();
                    new AdminDashboardController(admin, dashboardView, userService, adminService, reportService);
                    view.getFrame().dispose();
                } else {
                    JOptionPane.showMessageDialog(view.getFrame(), "Invalid admin email or password");
                }
            }
        });
    }
}