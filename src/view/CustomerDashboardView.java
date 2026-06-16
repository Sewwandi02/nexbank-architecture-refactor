package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.math.BigDecimal;

public class CustomerDashboardView extends BaseView {

    private final JButton transferBtn = new JButton("Transfer Money");
    private final JButton depositBtn = new JButton("Deposit Money");
    private final JButton withdrawBtn = new JButton("Withdraw Money");
    private final JButton statementBtn = new JButton("Request Statement");
    private final JButton backBtn = new JButton("Back");

    private final JLabel nameLabel = new JLabel("");
    private final JLabel balanceLabel = new JLabel("");

    public CustomerDashboardView() {
        super("Customer Dashboard");
        initializeComponents();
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

    @SuppressWarnings("deprecation")
    public void setBalance(BigDecimal balance) {
        balanceLabel.setText("Balance: ₹ " + balance.setScale(2, BigDecimal.ROUND_HALF_UP));
    }

    // Action listener subscription methods
    public void addTransferBtnListener(ActionListener l) {
        transferBtn.addActionListener(l);
    }

    public void addDepositBtnListener(ActionListener l) {
        depositBtn.addActionListener(l);
    }

    public void addWithdrawBtnListener(ActionListener l) {
        withdrawBtn.addActionListener(l);
    }

    public void addStatementBtnListener(ActionListener l) {
        statementBtn.addActionListener(l);
    }

    public void addBackBtnListener(ActionListener l) {
        backBtn.addActionListener(l);
    }
}