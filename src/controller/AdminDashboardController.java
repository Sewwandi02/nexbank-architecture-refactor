package controller;

import model.Admin;
import model.Customer;
import services.IUserService;
import services.IAdminService;
import services.IReportService;
import view.AdminDashboardView;
import view.WelcomeScreenView;

public class AdminDashboardController {

    private final AdminDashboardView view;
    private final Admin admin;
    private final IUserService userService;
    private final IAdminService adminService;
    private final IReportService reportService;

    public AdminDashboardController(Admin admin, AdminDashboardView view, IUserService userService, IAdminService adminService, IReportService reportService) {
        this.admin = admin;
        this.view = view;
        this.userService = userService;
        this.adminService = adminService;
        this.reportService = reportService;

        // Load stats from injected service
        loadStats();

        // Back button
        view.addBackBtnListener(e -> {
            WelcomeScreenView welcomeView = new WelcomeScreenView();
            new WelcomeScreenController(welcomeView, userService, adminService, reportService);
            view.getFrame().dispose();
        });

        // Search customer by account number
        view.addSearchBtnListener(e -> {
            String accNo = view.getSearchQuery();
            if (accNo.isEmpty()) {
                view.setResultText("Please enter an account number.");
            } else {
                searchCustomerByAccount(accNo);
            }
        });

        view.getFrame().setVisible(true);
    }

    private void loadStats() {
        view.setTotalCustomers(adminService.getTotalCustomers());
        view.setActiveAccounts(adminService.getActiveAccountsCount());
        view.setTotalTransactions(adminService.getTotalTransactionsCount());
    }

    private void searchCustomerByAccount(String accNo) {
        Customer customer = userService.getCustomerByAccountNumber(accNo);

        if (customer != null && customer.getAccount() != null) {
            String info = String.format(
                    "Name: %s\nEmail: %s\nAccount No: %s\nBalance: ₹ %.2f\nStatus: %s",
                    customer.getFullName(),
                    customer.getEmail(),
                    customer.getAccount().getAccountNumber(),
                    customer.getAccount().getBalance(),
                    customer.getAccount().getStatus()
            );
            view.setResultText(info);
        } else {
            view.setResultText("No customer found with account number: " + accNo);
        }
    }
}