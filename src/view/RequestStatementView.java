package view;

import model.Customer;
import model.Transaction;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class RequestStatementView extends BaseView {

    private final JTextField accountField = new JTextField();
    private final JTextField fromDateField = new JTextField();
    private final JTextField toDateField = new JTextField();
    private final JButton requestBtn = new JButton("Generate Statement");
    private final JButton backBtn = new JButton("Back");

    private final Customer customer;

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
            styleButton(btn, 200, 40);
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

    public String getFromDate() {
        return fromDateField.getText().trim();
    }

    public String getToDate() {
        return toDateField.getText().trim();
    }

    public void addRequestBtnListener(ActionListener l) {
        requestBtn.addActionListener(l);
    }

    public void addBackBtnListener(ActionListener l) {
        backBtn.addActionListener(l);
    }

    public void showStatementTable(List<Transaction> transactions) {
        if (transactions.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No transactions found for this period.");
            return;
        }

        String[] columns = {"ID", "Type", "Amount", "Description", "Target Acc", "Date/Time"};
        Object[][] data = new Object[transactions.size()][columns.length];

        for (int i = 0; i < transactions.size(); i++) {
            Transaction t = transactions.get(i);
            data[i][0] = t.getTransactionId();
            data[i][1] = t.getType();
            data[i][2] = t.getAmount();
            data[i][3] = t.getDescription();
            data[i][4] = t.getTargetAccId() != null ? t.getTargetAccId() : "-";
            data[i][5] = t.getCreatedAt();
        }

        JTable table = new JTable(new DefaultTableModel(data, columns));
        table.setAutoCreateRowSorter(true);
        table.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(800, 400));

        JFrame reportFrame = new JFrame("Bank Statement");
        reportFrame.setSize(900, 500);
        reportFrame.setLocationRelativeTo(null);
        reportFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.add(scrollPane);
        reportFrame.add(panel);
        reportFrame.setVisible(true);
    }
}