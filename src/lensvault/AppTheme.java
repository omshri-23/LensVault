
package lensvault;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.BorderFactory;

public class AppTheme {

    // Main Colors
    public static final Color BACKGROUND = new Color(23, 25, 29);
    public static final Color SIDEBAR = new Color(41, 45, 51);
    public static final Color CARD = Color.WHITE;
    public static final Color GOLD = new Color(230, 169, 74);

    // Text Colors
    public static final Color TEXT = new Color(244, 241, 234);
    public static final Color SECONDARY_TEXT = new Color(167, 169, 172);
    public static final Color BORDER = new Color(225, 225, 225);

    // Fonts
 // Typography
    public static final Font NORMAL =
            new Font("Segoe UI", Font.PLAIN, 14);

    public static final Font HEADING =
            new Font("Segoe UI", Font.BOLD, 27);

    public static final Font SUBHEADING =
            new Font("Segoe UI", Font.PLAIN, 15);

    public static final Font SMALL =
            new Font("Segoe UI", Font.PLAIN, 12);

    public static final Font BUTTON =
            new Font("Segoe UI", Font.BOLD, 13);

    // Button Styling
    public static void styleButton(JButton button) {
    	button.setFont(BUTTON);
        button.setBackground(GOLD);
        button.setForeground(BACKGROUND);
        button.setFocusPainted(false);
        button.setBorder(
                BorderFactory.createEmptyBorder(10, 18, 10, 18)
        );
        button.setOpaque(true);
    }
}
