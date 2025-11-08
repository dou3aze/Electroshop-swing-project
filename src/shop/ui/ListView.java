package shop.ui;

import java.awt.*;
import javax.swing.*;
import shop.util.Palette;

public class ListView extends JPanel implements CategoryPanel.CategorySelectionListener {
    private JPanel productsPanel;
    private ProductCardPanel productCardPanel;

    public ListView() {
        initializeComponents();
        setupLayout();
        setupStyling();
    }

    private void initializeComponents() {
        productsPanel = new JPanel();
        productCardPanel = new ProductCardPanel();
    }

    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Products with scroll
        JScrollPane scrollPane = new JScrollPane(productsPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void setupStyling() {
        productsPanel.setLayout(new BoxLayout(productsPanel, BoxLayout.Y_AXIS));
        productsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        productsPanel.setBackground(Palette.PANEL_BG);

        
        productsPanel.add(productCardPanel);
    }

    @Override
    public void categorySelected(String category) {
        if (productCardPanel != null) {
            productCardPanel.filterByCategory(category);
        }
    }
}