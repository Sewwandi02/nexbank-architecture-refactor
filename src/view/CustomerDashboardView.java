package view;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class CustomerDashboardView extends BaseView {

    public JButton transferBtn = new JButton("Transfer Money");
    public JButton depositBtn = new JButton("Deposit Money");
    public JButton withdrawBtn = new JButton("Withdraw Money");
    public JButton statementBtn = new JButton("Request Statement");
    public JButton backBtn = new JButton("Back");

    public JLabel nameLabel = new JLabel("");
    public JLabel balanceLabel = new JLabel(""); // For account balance

    public CustomerDashboardView() {
        super("Customer Dashboard");
        initializeComponents(); // safe now
    }

    @Override
    protected void initializeComponents() {

        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(150, 400, 150, 400));

        JLabel welcomeLabel = new JLabel("Welcome Back,");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 22));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameLabel.setFont(new Font("Arial", Font.BOLD, 28));
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        balanceLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        balanceLabel.setForeground(Color.GREEN);
        balanceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel actionLabel = new JLabel("What would you like to do?");
        actionLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        actionLabel.setForeground(Color.LIGHT_GRAY);
        actionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton[] buttons = {transferBtn, depositBtn, withdrawBtn, statementBtn, backBtn};
        for (JButton btn : buttons) {
            styleButton(btn, 220, 40);
        }

        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(welcomeLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(nameLabel);
        mainPanel.add(Box.createVerticalStrut(5));
        mainPanel.add(balanceLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(actionLabel);
        mainPanel.add(Box.createVerticalStrut(25));

        for (JButton btn : buttons) {
            mainPanel.add(btn);
            mainPanel.add(Box.createVerticalStrut(15));
        }
    }

    public void setCustomerName(String name) {
        nameLabel.setText(name);
    }

    public void setBalance(BigDecimal balance) {
        balanceLabel.setText("Balance: ₹ " + balance.setScale(2, BigDecimal.ROUND_HALF_UP));
    }
}