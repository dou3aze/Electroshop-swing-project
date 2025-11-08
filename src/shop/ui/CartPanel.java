package shop.ui;

import java.awt.*;
import javax.swing.*;

/**
 * Simple placeholder panel for the cart UI.
 */
public class CartPanel extends JPanel {
	public CartPanel() {
		setLayout(new BorderLayout());
		JLabel label = new JLabel("Your cart is empty.", SwingConstants.CENTER);
		label.setFont(new Font("Arial", Font.PLAIN, 18));
		add(label, BorderLayout.CENTER);
	}
}
