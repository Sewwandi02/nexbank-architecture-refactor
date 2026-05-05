package view;

import javax.swing.*;
import java.awt.*;

public class WelcomeScreenView extends BaseView {

    private JButton customerBtn = new JButton("Customer Login");
    private JButton adminBtn = new JButton("Admin Portal");

    public WelcomeScreenView() {
        super("NEXBANK ENTERPRISE");
        initializeComponents();
    }

    @Override
    protected void initializeComponents() {
        mainPanel.setLayout(new BorderLayout());

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0)); // flush left & top
        header.setOpaque(false);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0)); // no padding at all

        JLabel logoMain = new JLabel("NEXBANK");
        logoMain.setFont(new Font("SansSerif", Font.BOLD, 32));
        logoMain.setForeground(new Color(0, 200, 255));

        JLabel logoSub = new JLabel("ENTERPRISE");
        logoSub.setFont(new Font("SansSerif", Font.PLAIN, 18));
        logoSub.setForeground(new Color(200, 255, 255));

        JPanel logoPanel = new JPanel();
        logoPanel.setOpaque(false);
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.add(logoMain);
        logoPanel.add(logoSub);

        header.add(logoPanel);
        mainPanel.add(header, BorderLayout.NORTH);

        JPanel heroContent = new JPanel();
        heroContent.setLayout(new BoxLayout(heroContent, BoxLayout.Y_AXIS));
        heroContent.setOpaque(false);
        heroContent.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0)); // minimal top gap

        JLabel heroTitle1 = new JLabel("The Unified Platform for");
        heroTitle1.setFont(new Font("SansSerif", Font.BOLD, 48));
        heroTitle1.setForeground(Color.WHITE);
        heroTitle1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heroTitle2 = new JLabel("Modern Enterprise Banking.");
        heroTitle2.setFont(new Font("SansSerif", Font.BOLD, 48));
        heroTitle2.setForeground(Color.WHITE);
        heroTitle2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heroSubtitle1 = new JLabel("One ecosystem, two tailored experiences. Empowering customer relationships");
        heroSubtitle1.setFont(new Font("SansSerif", Font.PLAIN, 16));
        heroSubtitle1.setForeground(new Color(180, 180, 180));
        heroSubtitle1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heroSubtitle2 = new JLabel("and streamlining administrative operations.");
        heroSubtitle2.setFont(new Font("SansSerif", Font.PLAIN, 16));
        heroSubtitle2.setForeground(new Color(180, 180, 180));
        heroSubtitle2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 15));
        styleButton(customerBtn, 180, 50);
        styleButton(adminBtn, 180, 50);
        buttonPanel.add(customerBtn);
        buttonPanel.add(adminBtn);

        heroContent.add(heroTitle1);
        heroContent.add(heroTitle2);
        heroContent.add(Box.createRigidArea(new Dimension(0, 10)));
        heroContent.add(heroSubtitle1);
        heroContent.add(heroSubtitle2);
        heroContent.add(Box.createRigidArea(new Dimension(0, 20)));
        heroContent.add(buttonPanel);

        mainPanel.add(heroContent, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.CENTER, 40, 10));
        footer.setOpaque(false);
        String[] footerItems = {"© 2026 NEXBANK", "Privacy Policy", "Terms of Service", "Contact"};
        for (String item : footerItems) {
            JLabel label = new JLabel(item);
            label.setForeground(new Color(180, 180, 180));
            label.setFont(new Font("SansSerif", Font.PLAIN, 12));
            footer.add(label);
        }
        mainPanel.add(footer, BorderLayout.SOUTH);
    }

    public JButton getCustomerBtn() { return customerBtn; }
    public JButton getAdminBtn() { return adminBtn; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WelcomeScreenView().show());
    }
}