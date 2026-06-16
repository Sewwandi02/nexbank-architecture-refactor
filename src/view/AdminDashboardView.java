package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class AdminDashboardView extends BaseView {

    private final JTextField searchField = new JTextField();
    private final JButton searchBtn = new JButton("Search Customer");
    private final JButton backBtn = new JButton("Back");
    private final JTextArea resultArea = new JTextArea(6, 30);

    private final JLabel totalCustomersLabel = new JLabel("Total Customers: 0");
    private final JLabel activeAccountsLabel = new JLabel("Active Accounts: 0");
    private final JLabel totalTransactionsLabel = new JLabel("Total Transactions: 0");

    private final JLabel titleLabel = new JLabel("Admin Dashboard");
    private final JLabel subLabel = new JLabel("Search and manage customers by account number");

    public AdminDashboardView() {
        super("Admin Dashboard");
        initializeComponents();
    }

    @Override
    protected void initializeComponents() {
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(80, 350, 80, 350));

        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        subLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        subLabel.setForeground(Color.LIGHT_GRAY);
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(1, 3, 30, 0));
        statsPanel.setOpaque(false);
        statsPanel.setMaximumSize(new Dimension(700, 60));

        JLabel[] statsLabels = {totalCustomersLabel, activeAccountsLabel, totalTransactionsLabel};
        for (JLabel lbl : statsLabels) {
            lbl.setFont(new Font("Arial", Font.BOLD, 18));
            lbl.setForeground(Color.CYAN);
            lbl.setHorizontalAlignment(SwingConstants.CENTER);
            statsPanel.add(lbl);
        }

        searchField.setMaximumSize(new Dimension(350, 40));
        searchField.setFont(new Font("Arial", Font.PLAIN, 16));
        searchField.setAlignmentX(Component.CENTER_ALIGNMENT);

        styleButton(searchBtn, 220, 45);
        styleButton(backBtn, 220, 45);

        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);
        resultArea.setFont(new Font("Arial", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setMaximumSize(new Dimension(500, 150));
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1, true));

        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(subLabel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(statsPanel);
        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(searchField);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(searchBtn);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(scrollPane);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(backBtn);
    }

    public void setTotalCustomers(int total) {
        totalCustomersLabel.setText("Total Customers: " + total);
    }

    public void setActiveAccounts(int total) {
        activeAccountsLabel.setText("Active Accounts: " + total);
    }

    public void setTotalTransactions(int total) {
        totalTransactionsLabel.setText("Total Transactions: " + total);
    }

    public String getSearchQuery() {
        return searchField.getText().trim();
    }

    public void setResultText(String text) {
        resultArea.setText(text);
    }

    public void addSearchBtnListener(ActionListener l) {
        searchBtn.addActionListener(l);
    }

    public void addBackBtnListener(ActionListener l) {
        backBtn.addActionListener(l);
    }
}