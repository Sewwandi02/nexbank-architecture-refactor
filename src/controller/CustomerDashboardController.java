package controller;

import model.Customer;
import services.UserService;
import view.*;

import java.math.BigDecimal;

public class CustomerDashboardController {

    private CustomerDashboardView view;
    private Customer customer;
    private UserService userService;

    public CustomerDashboardController(CustomerDashboardView view, Customer customer) {
        this.view = view;
        this.customer = customer;
        this.userService = new UserService();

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
        view.depositBtn.addActionListener(e -> {
            DepositeMoneyView depositView = new DepositeMoneyView();
            new DepositMoneyController(depositView, customer, this);
            view.getFrame().setVisible(false);
        });

        // Withdraw Button
        view.withdrawBtn.addActionListener(e -> {
            WithdrawMoneyView withdrawView = new WithdrawMoneyView(customer);
            new WithdrawMoneyController(withdrawView, customer, this);
            view.getFrame().setVisible(false);
        });

        // Transfer Button
        view.transferBtn.addActionListener(e -> {
            TransferMoneyView transferView = new TransferMoneyView(customer);
            new TransferMoneyController(transferView, customer, this);
            view.getFrame().setVisible(false);
        });

// Request Statement Button
        view.statementBtn.addActionListener(e -> {
            RequestStatementView statementView = new RequestStatementView(customer);
            // Pass the current dashboard frame
            new RequestStatementController(statementView, customer, view.getFrame());
            view.getFrame().setVisible(false); // hide dashboard while in statement view
        });

        // Back to Welcome Screen
        view.backBtn.addActionListener(e -> {
            new WelcomeScreenView();
            view.getFrame().dispose();
        });
    }

    // Refresh the dashboard after a transaction
    public void refreshBalance() {
        BigDecimal updatedBalance = customer.getAccount().getBalance();
        view.setBalance(updatedBalance);
    }

    // Show dashboard again
    public void showDashboard() {
        refreshBalance();
        view.getFrame().setVisible(true);
    }
}