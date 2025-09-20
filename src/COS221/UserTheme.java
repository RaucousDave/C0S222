package COS221;

import java.awt.Color;
import java.awt.Font;

public class UserTheme {
    // 🎨 Colors
    public static final Color BACKGROUND = Color.decode("#121212"); // dark base
    public static final Color PANEL = Color.decode("#1f1f1f"); // card-like panel
    public static final Color ACCENT = Color.decode("#bb86fc"); // purple accent
    public static final Color ACCENT_HOVER = Color.decode("#985eff");
    public static final Color TEXT_PRIMARY = Color.WHITE;
    public static final Color TEXT_SECONDARY = Color.decode("#b0b0b0");
    public static final Color ERROR = Color.decode("#cf6679");

    // 🔤 Fonts
    public static final Font TITLE_FONT = new Font("SansSerif", Font.BOLD, 18);
    public static final Font LABEL_FONT = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font INPUT_FONT = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font BUTTON_FONT = new Font("SansSerif", Font.BOLD, 14);

    // 🖱️ Button style helper
    public static void styleButton(javax.swing.JButton button) {
        button.setBackground(ACCENT);
        button.setForeground(TEXT_PRIMARY);
        button.setFont(BUTTON_FONT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
    }
}
