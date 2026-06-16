package controller;

import model.Customer;
import services.IUserService;
import view.DepositeMoneyView;

import javax.swing.*;
import java.math.BigDecimal;

public class DepositMoneyController {

    private final DepositeMoneyView view;
    private final Customer customer;
    private final IUserService userService;
    private final CustomerDashboardController dashboardController;

    public DepositMoneyController(DepositeMoneyView view, Customer customer, CustomerDashboardController dashboardController, IUserService userService) {
        this.view = view;
        this.customer = customer;
        this.userService = userService;
        this.dashboardController = dashboardController;

        initializeActions();

        view.getFrame().setVisible(true);
    }

    private void initializeActions() {
        view.addDepositBtnListener(e -> {
            String amountText = view.getAmountText();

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
                    view.getFrame().dispose();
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

        view.addBackBtnListener(e -> {
            view.getFrame().dispose();
            dashboardController.showDashboard();
        });
    }
}