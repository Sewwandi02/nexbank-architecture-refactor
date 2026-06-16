package controller;

import model.Customer;
import services.IUserService;
import services.IAdminService;
import services.IReportService;
import view.TransferMoneyView;

import javax.swing.*;
import java.math.BigDecimal;

public class TransferMoneyController {

    private final TransferMoneyView view;
    private final Customer customer;
    private final IUserService userService;
    private final CustomerDashboardController dashboardController;

    public TransferMoneyController(TransferMoneyView view, Customer customer, CustomerDashboardController dashboardController,
                                   IUserService userService, IAdminService adminService, IReportService reportService) {
        this.view = view;
        this.customer = customer;
        this.userService = userService;
        this.dashboardController = dashboardController;

        initializeActions();

        view.getFrame().setVisible(true);
    }

    private void initializeActions() {
        view.addTransferBtnListener(e -> {
            String receiverAcc = view.getReceiverAccountNumber();
            String amountText = view.getAmountText();

            if (receiverAcc.isEmpty() || amountText.isEmpty()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Please fill all fields");
                return;
            }

            try {
                BigDecimal amount = new BigDecimal(amountText);
                boolean success = userService.transfer(customer, receiverAcc, amount);

                if (success) {
                    JOptionPane.showMessageDialog(view.getFrame(),
                            "Transfer Successful\nNew Balance: " + customer.getAccount().getBalance());
                    view.getFrame().dispose();
                    dashboardController.showDashboard();
                } else {
                    JOptionPane.showMessageDialog(view.getFrame(), "Transfer failed (DB error or invalid receiver)");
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