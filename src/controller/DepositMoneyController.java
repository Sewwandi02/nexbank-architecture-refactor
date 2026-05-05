package controller;

import model.Customer;
import services.UserService;
import view.DepositeMoneyView;

import javax.swing.*;
import java.math.BigDecimal;

public class DepositMoneyController {

    private DepositeMoneyView view;
    private Customer customer;
    private UserService userService;
    private CustomerDashboardController dashboardController;

    public DepositMoneyController(DepositeMoneyView view, Customer customer, CustomerDashboardController dashboardController) {
        this.view = view;
        this.customer = customer;
        this.userService = new UserService();
        this.dashboardController = dashboardController;

        initializeActions();

        view.getFrame().setVisible(true);
    }

    private void initializeActions() {
        view.depositBtn.addActionListener(e -> {
            String amountText = view.amountField.getText().trim();

            if (amountText.isEmpty()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Please enter an amount");
                return;
            }

            try {
                BigDecimal amount = new BigDecimal(amountText);

                boolean success = userService.deposit(customer, amount);

                if (success) {
                    JOptionPane.showMessageDialog(view.getFrame(),
                            "Deposit Successful\nNew Balance: " + customer.getAccount().getBalance());

                    // Close deposit window
                    view.getFrame().dispose();

                    // Refresh and show dashboard
                    dashboardController.showDashboard();

                } else {
                    JOptionPane.showMessageDialog(view.getFrame(), "Deposit failed (DB error)");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(view.getFrame(), "Invalid amount format");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(view.getFrame(), ex.getMessage());
            }
        });

        view.backBtn.addActionListener(e -> {
            view.getFrame().dispose();
            dashboardController.showDashboard(); // return to dashboard without deposit
        });
    }
}