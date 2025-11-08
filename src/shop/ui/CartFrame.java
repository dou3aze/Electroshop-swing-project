package shop.ui;

import java.awt.*;
import javax.swing.*;

/**
 * Simple CartFrame that displays the CartPanel.
 */
public class CartFrame extends JFrame {

	public CartFrame() {
		super("Your Cart");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(800, 600);
		setLocationRelativeTo(null);
		// Use BorderLayout so we can show the application's Navbar at the top
		setLayout(new BorderLayout());
		add(new NavbarPanel(), BorderLayout.NORTH);
		add(new CartPanel(), BorderLayout.CENTER);
	}
}
