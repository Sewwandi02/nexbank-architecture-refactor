package controller;

import model.Customer;
import services.UserService;
import view.*;

import javax.swing.*;
import java.math.BigDecimal;

public class WithdrawMoneyController {

    private WithdrawMoneyView view;
    private Customer customer;
    private UserService userService;
    private CustomerDashboardController dashboardController;

    public WithdrawMoneyController(WithdrawMoneyView view, Customer customer, CustomerDashboardController dashboardController) {
        this.view = view;
        this.customer = customer;
        this.userService = new UserService();
        this.dashboardController = dashboardController;

        initializeActions();

        view.getFrame().setVisible(true);
    }

    private void initializeActions() {

        view.withdrawBtn.addActionListener(e -> {
            String amountText = view.amountField.getText().trim();

            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Please enter an amount");
                return;
            }

            try {
                BigDecimal amount = new BigDecimal(amountText);
                boolean success = userService.withdraw(customer, amount);

                if (success) {
                    JOptionPane.showMessageDialog(view.getFrame(),
                            "Withdrawal Successful\nNew Balance: " + customer.getAccount().getBalance());

                    // Close Withdraw window
                    view.getFrame().dispose();

                    // Reopen dashboard with updated balance
                    CustomerDashboardView dashboardView = new CustomerDashboardView();
                    new CustomerDashboardController(dashboardView, customer);

                } else {
                    JOptionPane.showMessageDialog(view.getFrame(), "Withdrawal failed (DB error)");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view.getFrame(), "Invalid amount format");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(view.getFrame(), ex.getMessage());
            }
        });

        view.backBtn.addActionListener(e -> {
            view.getFrame().dispose();
            // Reopen dashboard without making a transaction
            CustomerDashboardView dashboardView = new CustomerDashboardView();
            new CustomerDashboardController(dashboardView, customer);
        });
    }
}