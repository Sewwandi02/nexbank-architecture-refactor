package view;

import javax.swing.*;
import java.awt.*;

public abstract class BaseView {

    protected JFrame frame;
    protected JPanel mainPanel;
    protected final int WIDTH = 1200;
    protected final int HEIGHT = 800;
    protected String title;

    public BaseView(String title) {
        this.title = title;

        frame = new JFrame(title);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        setupMainPanel();

        frame.setContentPane(mainPanel);
    }

    private void setupMainPanel() {
        mainPanel = new JPanel() {
            private Image backgroundImage = new ImageIcon(
                    getClass().getResource("/resources/hero.png")
            ).getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                g2.dispose();
            }
        };

        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(100, 300, 100, 300));
    }

    protected abstract void initializeComponents();

    protected void styleButton(JButton button, int width, int height) {
        if (button == null) {
            throw new IllegalArgumentException("Button is null");
        }
        button.setFocusPainted(false);
        button.setMaximumSize(new Dimension(width, height));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
    }

    // Show the frame
    public void show() {
        frame.setVisible(true);
    }

    public JFrame getFrame() {
        return frame;
    }
}