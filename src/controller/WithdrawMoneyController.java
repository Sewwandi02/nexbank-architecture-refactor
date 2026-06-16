package controller;

import model.Customer;
import services.IUserService;
import services.IAdminService;
import services.IReportService;
import view.WithdrawMoneyView;

import javax.swing.*;
import java.math.BigDecimal;

public class WithdrawMoneyController {

    private final WithdrawMoneyView view;
    private final Customer customer;
    private final IUserService userService;
    private final CustomerDashboardController dashboardController;

    public WithdrawMoneyController(WithdrawMoneyView view, Customer customer, CustomerDashboardController dashboardController,
                                   IUserService userService, IAdminService adminService, IReportService reportService) {
        this.view = view;
        this.customer = customer;
        this.userService = userService;
        this.dashboardController = dashboardController;

        initializeActions();

        view.getFrame().setVisible(true);
    }

    private void initializeActions() {
        view.addWithdrawBtnListener(e -> {
            String amountText = view.getAmountText();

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
                    view.getFrame().dispose();
                    dashboardController.showDashboard();
                } else {
                    JOptionPane.showMessageDialog(view.getFrame(), "Withdrawal failed (DB error)");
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