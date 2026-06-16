package controller;

import model.Customer;
import model.Transaction;
import services.IReportService;
import view.RequestStatementView;

import javax.swing.*;
import java.util.List;

public class RequestStatementController {

    private final RequestStatementView view;
    private final IReportService reportService;
    private final Customer customer;
    private final CustomerDashboardController dashboardController;

    public RequestStatementController(RequestStatementView view, Customer customer, CustomerDashboardController dashboardController, IReportService reportService) {
        this.view = view;
        this.customer = customer;
        this.dashboardController = dashboardController;
        this.reportService = reportService;

        initializeActions();

        view.getFrame().setVisible(true);
    }

    private void initializeActions() {
        view.addRequestBtnListener(e -> {
            String fromDate = view.getFromDate();
            String toDate = view.getToDate();

            if (fromDate.isEmpty() || toDate.isEmpty()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Please fill all fields");
                return;
            }

            List<Transaction> transactions = reportService.getTransactions(customer, fromDate, toDate);
            view.showStatementTable(transactions);
        });

        view.addBackBtnListener(e -> {
            view.getFrame().dispose();
            dashboardController.showDashboard();
        });
    }
}