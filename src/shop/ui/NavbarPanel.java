package shop.ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import shop.util.Palette;

public class NavbarPanel extends JPanel {
    private JLabel titleLabel;
    private JButton cartButton;
    private JTextField searchField;
    private JButton listButton;

    public NavbarPanel() {
        initializeComponents();
        setupLayout();
        setupStyling();
    }

    private void initializeComponents() {
        titleLabel = new JLabel("ElectroShop");
        cartButton = new RoundedButton("Cart");
        // when cart button is clicked, open CartFrame
        cartButton.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                CartFrame cartFrame = new CartFrame();
                cartFrame.setVisible(true);
            });
        });
        searchField = new JTextField();
        listButton = new RoundedButton("Search");
    }

    private void setupLayout() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(getWidth(), 60));

        // Title on the left
        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.add(titleLabel);
        add(leftPanel, BorderLayout.WEST);

        // search + list button
        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 12));
        centerPanel.add(searchField);
        centerPanel.add(listButton);
        add(centerPanel, BorderLayout.CENTER);

        // Cart button on the right
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.add(cartButton);
        add(rightPanel, BorderLayout.EAST);
    }

    private void setupStyling() {
    //  dark blue  from palette
    setBackground(Palette.DARK_NAVY);

        // Style title
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
    titleLabel.setForeground(Palette.TEXT_ON_DARK);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        // Style search field
        searchField.setPreferredSize(new Dimension(700,  thirtyFour()));
        searchField.setFont(new Font("Arial", Font.PLAIN, 16));
        searchField.setBackground(Color.WHITE);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));

    styleListButton(listButton);

    styleButton(cartButton);

        Component[] panels = getComponents();
        for (Component panel : panels) {
            if (panel instanceof JPanel) {
                ((JPanel) panel).setOpaque(false);
            }
        }
    }

    private int thirtyFour() {
        return 34;
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Palette.TEXT_ON_DARK);
        button.setBackground(Palette.DARK_NAVY);
        button.setBorder(BorderFactory.createLineBorder(Palette.TEXT_ON_DARK, 2, true));
        button.setFocusPainted(false);
        Dimension fixed = new Dimension(100, 42);
        button.setPreferredSize(fixed);
        button.setMinimumSize(fixed);
        button.setMaximumSize(fixed);
    }

    private void styleListButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 14));

        button.setForeground(Palette.TEXT_ON_DARK);
        button.setBackground(Palette.DARK_NAVY);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Palette.TEXT_ON_DARK, 1, true),
            BorderFactory.createEmptyBorder(4, 12, 4, 12)
        ));
        button.setFocusPainted(false);
        Dimension fixed = new Dimension(120, 42);
        button.setPreferredSize(fixed);
        button.setMinimumSize(fixed);
        button.setMaximumSize(fixed);
    }

    
    private static class RoundedButton extends JButton {
        private static final int ARC = 28;

        public RoundedButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
            setHorizontalAlignment(SwingConstants.CENTER);
            setMargin(new Insets(6, 12, 6, 12));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            Color bg = getBackground();
            if (getModel().isArmed() || getModel().isPressed()) {
                bg = Palette.DARK_NAVY_ACCENT;
            }

            g2.setColor(bg);
            g2.fillRoundRect(0, 0, w - 1, h - 1, ARC, ARC);

            // border
            g2.setColor(Palette.TEXT_ON_DARK);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(0, 0, w - 1, h - 1, ARC, ARC);

            g2.dispose();

            super.paintComponent(g);
        }

        @Override
        public void setContentAreaFilled(boolean b) {
            
        }
    }
}