package view;

import javax.swing.*;
import java.awt.*;

public class LoginView extends BaseView {

    public JPanel mainContainer;
    public CardLayout cardLayout;

    public JTextField loginEmailField;
    public JPasswordField loginPassField;
    public JButton loginBtn;
    public JButton regLink;

    public JTextField regNameField;
    public JTextField regNicField;
    public JTextField regEmailField;
    public JTextField regUserField;
    public JTextField regAddressField;
    public JTextField regAccNoField;
    public JPasswordField regPassField;
    public JButton registerBtn;
    public JButton backBtn;

    public LoginView() {
        super("NEXBANK - Authentication");
        initializeComponents();


        regLink.addActionListener(e -> cardLayout.show(mainContainer, "REGISTER"));
        backBtn.addActionListener(e -> cardLayout.show(mainContainer, "LOGIN"));
    }

    @Override
    protected void initializeComponents() {

        cardLayout = new CardLayout();

        mainContainer = new JPanel(cardLayout) {
            private Image backgroundImage = new ImageIcon(getClass().getResource("/resources/hero.png")).getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                g2.dispose();
            }
        };
        mainContainer.setOpaque(false);

        mainContainer.add(createLoginPanel(), "LOGIN");
        mainContainer.add(createRegisterPanel(), "REGISTER");

        frame.setContentPane(mainContainer);
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(150, 400, 150, 400));

        JLabel header = new JLabel("NEXBANK");
        header.setFont(new Font("SansSerif", Font.BOLD, 48));
        header.setForeground(new Color(0, 200, 255));
        header.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Login to your account");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 20));
        subtitle.setForeground(new Color(200, 200, 200));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginEmailField = new JTextField();
        styleTextField(loginEmailField, "Email");

        loginPassField = new JPasswordField();
        styleTextField(loginPassField, "Password");

        loginBtn = new JButton("Login");
        styleButton(loginBtn, 180, 50); // use BaseView styling

        JPanel footer = new JPanel();
        footer.setOpaque(false);
        JLabel askLabel = new JLabel("New to NEXBANK? ");
        askLabel.setForeground(new Color(200, 200, 200));

        regLink = new JButton("Register");
        regLink.setForeground(new Color(0, 200, 255));
        regLink.setContentAreaFilled(false);
        regLink.setBorderPainted(false);
        regLink.setFocusPainted(false);
        regLink.setCursor(new Cursor(Cursor.HAND_CURSOR));

        footer.add(askLabel);
        footer.add(regLink);

        panel.add(Box.createVerticalGlue());
        panel.add(header);
        panel.add(subtitle);
        panel.add(Box.createRigidArea(new Dimension(0, 40)));
        panel.add(loginEmailField);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(loginPassField);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        panel.add(loginBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(footer);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(100, 350, 100, 350));

        JLabel header = new JLabel("Create Account");
        header.setFont(new Font("SansSerif", Font.BOLD, 36));
        header.setForeground(new Color(0, 200, 255));
        header.setAlignmentX(Component.CENTER_ALIGNMENT);

        regNameField = new JTextField();
        regNicField = new JTextField();
        regEmailField = new JTextField();
        regUserField = new JTextField();
        regAddressField = new JTextField();
        regAccNoField = new JTextField();
        regPassField = new JPasswordField();

        JTextField[] fields = {regNameField, regNicField, regEmailField, regUserField, regAddressField, regAccNoField};
        String[] placeholders = {"Full Name", "NIC Number", "Email", "Username", "Address", "Account Number"};

        for (int i = 0; i < fields.length; i++) {
            styleTextField(fields[i], placeholders[i]);
        }
        styleTextField(regPassField, "Password");

        registerBtn = new JButton("Sign Up");
        styleButton(registerBtn, 180, 50);

        backBtn = new JButton("Back to Login");
        backBtn.setForeground(new Color(0, 200, 255));
        backBtn.setContentAreaFilled(false);
        backBtn.setBorderPainted(false);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        panel.add(Box.createVerticalGlue());
        panel.add(header);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));

        for (JTextField f : fields) {
            panel.add(f);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        panel.add(regPassField);
        panel.add(Box.createRigidArea(new Dimension(0, 25)));
        panel.add(registerBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(backBtn);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private void styleTextField(JTextField field, String title) {
        field.setMaximumSize(new Dimension(400, 50));
        field.setBackground(new Color(25, 25, 25, 180));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createTitledBorder(title));
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    public JButton getLoginBtn() { return loginBtn; }
    public JButton getRegLink() { return regLink; }
    public JButton getRegisterBtn() { return registerBtn; }
    public JButton getBackBtn() { return backBtn; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginView().show());
    }
}