package controller;

import model.Customer;
import services.ReportService;
import view.RequestStatementView;

import javax.swing.*;

public class RequestStatementController {

    private final RequestStatementView view;
    private final ReportService reportService;
    private final Customer customer;
    private final JFrame dashboardFrame; // original dashboard frame

    public RequestStatementController(RequestStatementView view, Customer customer, JFrame dashboardFrame) {
        this.view = view;
        this.customer = customer;
        this.dashboardFrame = dashboardFrame;
        this.reportService = new ReportService();

        initializeActions();
        view.getFrame().setVisible(true);
        dashboardFrame.setVisible(false); // hide dashboard while in statement view
    }

    private void initializeActions() {
        // Request Statement Button
        view.requestBtn.addActionListener(e -> {
            String fromDate = view.fromDateField.getText().trim();
            String toDate = view.toDateField.getText().trim();

            if (fromDate.isEmpty() || toDate.isEmpty()) {
                JOptionPane.showMessageDialog(view.getFrame(), "Please fill all fields");
                return;
            }

            // Show the statement in a table
            reportService.showStatement(customer, fromDate, toDate);
        });

        // Back Button
        view.backBtn.addActionListener(e -> {
            dashboardFrame.setVisible(true); // show the original dashboard
            view.getFrame().dispose(); // close the statement view
        });
    }
}