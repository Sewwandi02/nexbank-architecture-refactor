package controller;

import model.Customer;
import services.IUserService;
import services.IAdminService;
import services.IReportService;
import view.*;

import java.math.BigDecimal;

public class CustomerDashboardController {

    private final CustomerDashboardView view;
    private final Customer customer;
    private final IUserService userService;
    private final IAdminService adminService;
    private final IReportService reportService;

    public CustomerDashboardController(CustomerDashboardView view, Customer customer, IUserService userService, IAdminService adminService, IReportService reportService) {
        this.view = view;
        this.customer = customer;
        this.userService = userService;
        this.adminService = adminService;
        this.reportService = reportService;

        initializeView();
        initializeActions();

        view.getFrame().setVisible(true);
    }

    private void initializeView() {
        view.setCustomerName(customer.getFullName());
        view.setBalance(customer.getAccount().getBalance());
    }

    private void initializeActions() {
        // Deposit Button
        view.addDepositBtnListener(e -> {
            DepositeMoneyView depositView = new DepositeMoneyView();
            new DepositMoneyController(depositView, customer, this, userService);
            view.getFrame().setVisible(false);
        });

        // Withdraw Button
        view.addWithdrawBtnListener(e -> {
            WithdrawMoneyView withdrawView = new WithdrawMoneyView(customer);
            new WithdrawMoneyController(withdrawView, customer, this, userService, adminService, reportService);
            view.getFrame().setVisible(false);
        });

        // Transfer Button
        view.addTransferBtnListener(e -> {
            TransferMoneyView transferView = new TransferMoneyView(customer);
            new TransferMoneyController(transferView, customer, this, userService, adminService, reportService);
            view.getFrame().setVisible(false);
        });

        // Request Statement Button
        view.addStatementBtnListener(e -> {
            RequestStatementView statementView = new RequestStatementView(customer);
            new RequestStatementController(statementView, customer, this, reportService);
            view.getFrame().setVisible(false);
        });

        // Back to Welcome Screen
        view.addBackBtnListener(e -> {
            WelcomeScreenView welcomeView = new WelcomeScreenView();
            new WelcomeScreenController(welcomeView, userService, adminService, reportService);
            view.getFrame().dispose();
        });
    }

    public void refreshBalance() {
        BigDecimal updatedBalance = customer.getAccount().getBalance();
        view.setBalance(updatedBalance);
    }

    public void showDashboard() {
        refreshBalance();
        view.getFrame().setVisible(true);
    }
}