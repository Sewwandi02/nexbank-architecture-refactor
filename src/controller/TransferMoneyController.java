package controller;

import model.Customer;
import services.UserService;
import view.*;

import javax.swing.*;
import java.math.BigDecimal;

public class TransferMoneyController {

    private TransferMoneyView view;
    private Customer customer;
    private UserService userService;
    private CustomerDashboardController dashboardController;

    public TransferMoneyController(TransferMoneyView view, Customer customer, CustomerDashboardController dashboardController) {
        this.view = view;
        this.customer = customer;
        this.userService = new UserService();
        this.dashboardController = dashboardController;

        initializeActions();

        view.getFrame().setVisible(true);
    }

    private void initializeActions() {

        view.transferBtn.addActionListener(e -> {
            String receiverAcc = view.accountField.getText().trim();
            String amountText = view.amountField.getText().trim();

            if (receiverAcc.isEmpty() || amountText.isEmpty()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Please fill all fields");
                return;
            }

            try {
                BigDecimal amount = new BigDecimal(amountText);

                // Call UserService to transfer money
                boolean success = userService.transfer(customer, receiverAcc, amount);

                if (success) {
                    JOptionPane.showMessageDialog(view.getFrame(),
                            "Transfer Successful\nNew Balance: " + customer.getAccount().getBalance());

                    // Close Transfer window
                    view.getFrame().dispose();

                    // Reopen dashboard with updated balance
                    CustomerDashboardView dashboardView = new CustomerDashboardView();
                    new CustomerDashboardController(dashboardView, customer);

                } else {
                    JOptionPane.showMessageDialog(view.getFrame(), "Transfer failed (DB error or invalid receiver)");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view.getFrame(), "Invalid amount format");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(view.getFrame(), ex.getMessage());
            }
        });

        view.backBtn.addActionListener(e -> {
            view.getFrame().dispose();
            // Reopen dashboard without making a transfer
            CustomerDashboardView dashboardView = new CustomerDashboardView();
            new CustomerDashboardController(dashboardView, customer);
        });
    }
}