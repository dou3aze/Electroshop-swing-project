package shop.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import shop.util.Palette;

public class CategoryPanel extends JPanel {
    private JLabel categoriesLabel;
    private GradientButton[] categoryButtons;
    private String[] categories = {
        "All", "SmartPhones", "Laptops", "Audio", "Tablets", "Wearables", "Camera", "Gaming"
    };
    private String selectedCategory = null;
    private java.util.List<CategorySelectionListener> listeners = new java.util.ArrayList<>();

    public static interface CategorySelectionListener {
        void categorySelected(String category);
    }

    public CategoryPanel() {
        initializeComponents();
        setupLayout();
        setupStyling();
        setupEventListeners();
    }

    private void initializeComponents() {
        categoriesLabel = new JLabel("Categories");
        categoryButtons = new GradientButton[categories.length];
        for (int i = 0; i < categories.length; i++) {
            categoryButtons[i] = new GradientButton(categories[i]);
        }
    }

    private void setupLayout() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    setPreferredSize(new Dimension(240, getHeight()));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    setBackground(Palette.PANEL_BG);

        categoriesLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(categoriesLabel);
        add(Box.createRigidArea(new Dimension(0, 15)));

        for (GradientButton button : categoryButtons) {
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            add(button);
            add(Box.createRigidArea(new Dimension(0, 12)));
        }
    }

    private void setupStyling() {
        categoriesLabel.setFont(new Font("Arial", Font.BOLD, 18));
        categoriesLabel.setForeground(new Color(50, 50, 50));

        for (GradientButton button : categoryButtons) {
            button.setFont(new Font("Arial", Font.BOLD, Palette.CATEGORY_FONT_SIZE));
            button.setForeground(Palette.TEXT_ON_DARK);
            Dimension fixed = new Dimension(Palette.CATEGORY_BUTTON_WIDTH, Palette.CATEGORY_BUTTON_HEIGHT);
            button.setPreferredSize(fixed);
            button.setMaximumSize(fixed);
            button.setMinimumSize(fixed);
        }
    }

    private void setupEventListeners() {
        for (GradientButton button : categoryButtons) {
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // mark selection
                    for (GradientButton b : categoryButtons) {
                        b.setSelected(false);
                        b.repaint();
                    }
                    button.setSelected(true);
                    button.repaint();
                    selectedCategory = button.getText();
                    // notify listeners
                    notifyCategorySelected(selectedCategory);
                }
            });
        }
        // default select "All"
        if (categoryButtons.length > 0) {
            categoryButtons[0].setSelected(true);
            selectedCategory = categoryButtons[0].getText();
        }
    }

    public void addCategorySelectionListener(CategorySelectionListener l) {
        if (l != null) listeners.add(l);
    }

    public void removeCategorySelectionListener(CategorySelectionListener l) {
        listeners.remove(l);
    }

    private void notifyCategorySelected(String category) {
        for (CategorySelectionListener l : listeners) {
            try {
                l.categorySelected(category);
            } catch (Exception ex) {
                // ignore listener errors
            }
        }
    }

    public String getSelectedCategory() {
        return selectedCategory;
    }

   
    private static class GradientButton extends JButton {
        private static final int BASE_ARC = 56; // large arc to make pill shape

        public GradientButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
            setHorizontalAlignment(SwingConstants.CENTER);
            setMargin(new Insets(6, 12, 6, 12));
            setForeground(Palette.TEXT_ON_DARK);
            setBackground(Palette.DARK_NAVY);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int arc = Math.min(BASE_ARC, h);

            Color bg = isSelected() || getModel().isArmed() ? Palette.DARK_NAVY_ACCENT : Palette.DARK_NAVY;

            // fill
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, w - 1, h - 1, arc, arc);

            // subtle border 
            g2.setColor(new Color(30, 40, 60));
            g2.drawRoundRect(0, 0, w - 1, h - 1, arc, arc);

            g2.dispose();

            // ensure text is drawn on top
            super.paintComponent(g);
        }

        @Override
        public void setContentAreaFilled(boolean b) {
            
        }
    }
}