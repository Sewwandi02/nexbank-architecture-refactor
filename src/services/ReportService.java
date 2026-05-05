package services;

import model.Customer;
import model.Transaction;
import database.DatabaseManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.Timestamp;
import java.util.List;

public class ReportService {

    private final DatabaseManager db;

    public ReportService() {
        this.db = DatabaseManager.getInstance();
    }

    public List<Transaction> getTransactions(Customer customer, String fromDate, String toDate) {
        return db.fetchTransactionsByDate(customer.getAccount().getAccId(), fromDate, toDate);
    }

    public void showStatement(Customer customer, String fromDate, String toDate) {
        List<Transaction> transactions = getTransactions(customer, fromDate, toDate);
        if (transactions.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No transactions found for this period.");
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
        scrollPane.setPreferredSize(new java.awt.Dimension(800, 400));

        JFrame frame = new JFrame("Bank Statement");
        frame.setSize(900, 500);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.add(scrollPane);
        frame.add(panel);
        frame.setVisible(true);
    }
}