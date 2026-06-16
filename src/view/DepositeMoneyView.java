package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class DepositeMoneyView extends BaseView {

    private final JTextField amountField = new JTextField();
    private final JButton depositBtn = new JButton("Deposit");
    private final JButton backBtn = new JButton("Back");

    public DepositeMoneyView() {
        super("Deposit Money");
        initializeComponents();
    }

    @Override
    protected void initializeComponents() {
        JLabel titleLabel = new JLabel("Deposit Money");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel("Enter deposit details");
        subLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subLabel.setForeground(Color.LIGHT_GRAY);
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        amountField.setMaximumSize(new Dimension(300, 35));
        amountField.setBorder(BorderFactory.createTitledBorder("Amount"));
        amountField.setAlignmentX(JTextField.CENTER_ALIGNMENT);

        JButton[] buttons = {depositBtn, backBtn};
        for (JButton btn : buttons) styleButton(btn, 200, 40);

        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(subLabel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(amountField);
        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(depositBtn);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(backBtn);
    }

    public String getAmountText() {
        return amountField.getText().trim();
    }

    public void addDepositBtnListener(ActionListener l) {
        depositBtn.addActionListener(l);
    }

    public void addBackBtnListener(ActionListener l) {
        backBtn.addActionListener(l);
    }
}
