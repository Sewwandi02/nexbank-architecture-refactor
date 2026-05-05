package view;

import model.Customer;

import javax.swing.*;
import java.awt.*;

public class RequestStatementView extends BaseView {

    public JTextField accountField = new JTextField();
    public JTextField fromDateField = new JTextField();
    public JTextField toDateField = new JTextField();
    public JButton requestBtn = new JButton("Generate Statement");
    public JButton backBtn = new JButton("Back");

    private Customer customer;

    public RequestStatementView(Customer customer) {
        super("Request Statement");
        this.customer = customer;
        initializeComponents();
    }

    @Override
    protected void initializeComponents() {
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(150, 400, 150, 400));

        JLabel titleLabel = new JLabel("Bank Statement");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel("Select a date range to generate your statement");
        subLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subLabel.setForeground(Color.LIGHT_GRAY);
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        accountField.setText(customer.getAccount().getAccountNumber());
        accountField.setEditable(false);
        accountField.setMaximumSize(new Dimension(300, 35));
        accountField.setBorder(BorderFactory.createTitledBorder("Account Number"));
        accountField.setAlignmentX(Component.CENTER_ALIGNMENT);

        fromDateField.setMaximumSize(new Dimension(300, 35));
        fromDateField.setBorder(BorderFactory.createTitledBorder("From Date (YYYY-MM-DD)"));
        fromDateField.setAlignmentX(Component.CENTER_ALIGNMENT);

        toDateField.setMaximumSize(new Dimension(300, 35));
        toDateField.setBorder(BorderFactory.createTitledBorder("To Date (YYYY-MM-DD)"));
        toDateField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton[] buttons = {requestBtn, backBtn};
        for (JButton btn : buttons) {
            styleButton(btn, 200, 40); // use BaseView button styling
        }

        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(subLabel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(accountField);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(fromDateField);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(toDateField);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(requestBtn);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(backBtn);

        frame.setContentPane(mainPanel);
    }
}