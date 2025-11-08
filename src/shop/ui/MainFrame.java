package shop.ui;

import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame {
    private CategoryPanel categoryPanel;
    private ListView listView;
    private NavbarPanel navbarPanel;

    public MainFrame() {
        setTitle("ElectroShop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        initializeComponents();
        setupLayout();
    }

    private void initializeComponents() {
        categoryPanel = new CategoryPanel();
        listView = new ListView();
        navbarPanel = new NavbarPanel();
        
        categoryPanel.addCategorySelectionListener(listView);
        
        listView.categorySelected(categoryPanel.getSelectedCategory());
    }

    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Add navbar at the top
        add(navbarPanel, BorderLayout.NORTH);
        
        // Create main content area
        JPanel mainContent = new JPanel(new BorderLayout());
        
        // Add category panel on the left (which now includes search + list button)
        mainContent.add(categoryPanel, BorderLayout.WEST);
        
        // Add list view in the center
        mainContent.add(listView, BorderLayout.CENTER);
        
        add(mainContent, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainFrame().setVisible(true);
        });
    }
}