package view;

import model.Customer;

import javax.swing.*;
import java.awt.*;

public class TransferMoneyView extends BaseView {

    public JTextField accountField = new JTextField();
    public JTextField amountField = new JTextField();
    public JButton transferBtn = new JButton("Transfer");
    public JButton backBtn = new JButton("Back");

    private Customer customer;

    public TransferMoneyView(Customer customer) {
        super("Transfer Money");
        this.customer = customer;
        initializeComponents();
    }

    @Override
    protected void initializeComponents() {
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(150, 400, 150, 400));

        JLabel titleLabel = new JLabel("Transfer Money");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel("Enter transfer details");
        subLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subLabel.setForeground(Color.LIGHT_GRAY);
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        accountField.setMaximumSize(new Dimension(300, 35));
        accountField.setBorder(BorderFactory.createTitledBorder("Receiver Account Number"));
        accountField.setAlignmentX(Component.CENTER_ALIGNMENT);

        amountField.setMaximumSize(new Dimension(300, 35));
        amountField.setBorder(BorderFactory.createTitledBorder("Amount"));
        amountField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton[] buttons = {transferBtn, backBtn};
        for (JButton btn : buttons) {
            styleButton(btn, 200, 40); // BaseView styling
        }

        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(subLabel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(accountField);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(amountField);
        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(transferBtn);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(backBtn);

        frame.setContentPane(mainPanel);
    }
}