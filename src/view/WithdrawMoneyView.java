package view;

import model.Customer;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class WithdrawMoneyView extends BaseView {

    private final JTextField amountField = new JTextField();
    private final JButton withdrawBtn = new JButton("Withdraw");
    private final JButton backBtn = new JButton("Back");

    public WithdrawMoneyView(Customer customer) {
        super("Withdraw Money");
        initializeComponents();
    }

    @Override
    protected void initializeComponents() {
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(150, 400, 150, 400));

        JLabel titleLabel = new JLabel("Withdraw Money");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subLabel = new JLabel("Enter withdrawal details");
        subLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subLabel.setForeground(Color.LIGHT_GRAY);
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        amountField.setMaximumSize(new Dimension(300, 35));
        amountField.setBorder(BorderFactory.createTitledBorder("Amount"));
        amountField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton[] buttons = {withdrawBtn, backBtn};
        for (JButton btn : buttons) {
            styleButton(btn, 200, 40);
        }

        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(subLabel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(amountField);
        mainPanel.add(Box.createVerticalStrut(25));
        mainPanel.add(withdrawBtn);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(backBtn);
    }

    public String getAmountText() {
        return amountField.getText().trim();
    }

    public void addWithdrawBtnListener(ActionListener l) {
        withdrawBtn.addActionListener(l);
    }

    public void addBackBtnListener(ActionListener l) {
        backBtn.addActionListener(l);
    }
}