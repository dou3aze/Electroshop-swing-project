package shop.ui;

import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import shop.util.Palette;
import java.util.HashMap;
import java.util.Map;

public class ProductCardPanel extends JPanel {

    private java.util.List<CardEntry> cards = new java.util.ArrayList<>();
     private Map<String, ImageIcon> productImages = new HashMap<>();

    public ProductCardPanel() {
        loadProductImages();
        setupLayout();
        setupStyling();
        addSampleProducts();
    }
    private void loadProductImages() {
        try {
            // Load images
            productImages.put("MBP-16-2024", new ImageIcon("images/mcbook.jpg"));
            productImages.put("IP15P-256GB", new ImageIcon("images/iphone.jpg"));
            productImages.put("XM5-2024", new ImageIcon("images/headpones.jpg"));
            
        } catch (Exception e) {
            System.err.println("Error loading images: " + e.getMessage());
        }
    }

    private void setupLayout() {
        // three cards in a row
        setLayout(new GridLayout(1, 3, 16, 0));
        setPreferredSize(new Dimension(980, 420));
        setBackground(Palette.PANEL_BG);
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
    }

    private void setupStyling() {
        
    }

    private void addSampleProducts() {
        add(createProductCard(
            "MacBook Pro 16-inch",
            "Apple",
            "Laptops",
            "MBP-16-2024",
            "1 Year",
            "$2499.99"
        ));

        add(createProductCard(
            "iPhone 15 Pro",
            "Apple",
            "SmartPhones",
            "IP15P-256GB",
            "2 Years",
            "$1099.00"
        ));

        add(createProductCard(
            "WH-1000XM5",
            "Sony",
            "Audio",
            "XM5-2024",
            "1 Year",
            "$349.99"
        ));
    }

    private JComponent createProductCard(String title, String brand, String category, String model, String warranty, String price) {
        CardPanel card = new CardPanel();
        card.setLayout(new BorderLayout());

        // Image placeholder 
        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(0, 200));
        ImageIcon productImage = productImages.get(model);
        if (productImage != null) {
            imageLabel.setIcon(productImage);
        } else {
            imageLabel.setIcon(createPlaceholderIcon(180, 140));
        }
        card.add(imageLabel, BorderLayout.NORTH);

        // Center info
        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(new Color(34, 34, 34));

        JLabel brandLabel = new JLabel(brand);
        brandLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        brandLabel.setForeground(new Color(120, 130, 140));

        JLabel categoryPill = new JLabel(category);
        categoryPill.setOpaque(true);
        categoryPill.setBackground(new Color(235, 238, 242));
        categoryPill.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
        categoryPill.setFont(new Font("Arial", Font.PLAIN, 12));

        info.add(titleLabel);
        info.add(Box.createRigidArea(new Dimension(0, 6)));
        info.add(brandLabel);
        info.add(Box.createRigidArea(new Dimension(0, 8)));
        info.add(categoryPill);
        info.add(Box.createRigidArea(new Dimension(0, 8)));

        JLabel modelLabel = new JLabel("Model: " + model);
        modelLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        modelLabel.setForeground(new Color(115, 115, 125));

        JLabel warrantyLabel = new JLabel("Warranty: " + warranty);
        warrantyLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        warrantyLabel.setForeground(new Color(115, 115, 125));

        info.add(modelLabel);
        info.add(Box.createRigidArea(new Dimension(0, 4)));
        info.add(warrantyLabel);

        card.add(info, BorderLayout.CENTER);

        // Bottom row: price and add to cart button
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.setBorder(BorderFactory.createEmptyBorder(8, 12, 12, 12));

        JLabel priceLabel = new JLabel(price);
        priceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        priceLabel.setForeground(new Color(0, 128, 66));

        JButton addButton = new JButton("🛒  Add to Cart");
        addButton.setFont(new Font("Arial", Font.BOLD, 14));
        addButton.setForeground(Palette.TEXT_ON_DARK);
        addButton.setBackground(Palette.DARK_NAVY);
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        Dimension btnSize = new Dimension(140, 36);
        addButton.setPreferredSize(btnSize);
        addButton.setMinimumSize(btnSize);

        bottom.add(priceLabel, BorderLayout.WEST);
        bottom.add(addButton, BorderLayout.EAST);

        card.add(bottom, BorderLayout.SOUTH);

        // remember card with its category for filtering
        cards.add(new CardEntry(card, category));

        return card;
    }

    public void filterByCategory(String category) {
        if (category == null || "All".equalsIgnoreCase(category)) {
            // show all
            for (CardEntry e : cards) {
                e.panel.setVisible(true);
            }
        } else {
            for (CardEntry e : cards) {
                boolean show = category.equalsIgnoreCase(e.category) || e.category.equalsIgnoreCase(category);
                e.panel.setVisible(show);
            }
            // if none match, panels will be hidden -> empty view
        }
        revalidate();
        repaint();
    }

    private static class CardEntry {
        JComponent panel;
        String category;
        CardEntry(JComponent panel, String category) { this.panel = panel; this.category = category; }
    }

    private Icon createPlaceholderIcon(int w, int h) {
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(230, 230, 235));
        g.fillRoundRect(0, 0, w, h, 16, 16);

        // inner darker rectangle to simulate a photo
        g.setColor(new Color(200, 205, 210));
        g.fillRoundRect(10, 10, w - 20, h - 20, 12, 12);

        g.dispose();
        return new ImageIcon(img);
    }

    /**
     * Card panel with rounded white background
     */
    private static class CardPanel extends JPanel {
        private static final int ARC = 18;

        public CardPanel() {
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // shadow
            g2.setColor(new Color(0, 0, 0, 12));
            g2.fillRoundRect(4, 6, w - 8, h - 8, ARC, ARC);

            // main white card
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, w - 8, h - 10, ARC, ARC);

            // subtle border
            g2.setColor(new Color(220, 220, 225));
            g2.drawRoundRect(0, 0, w - 8, h - 10, ARC, ARC);

            g2.dispose();

            super.paintComponent(g);
        }
    }
}