package COS221;

import java.awt.Color;
import java.awt.Font;

public class Theme {

    // Colors
    public static final Color BACKGROUND = Color.decode("#1e1e1e"); // dark background
    public static final Color PANEL = Color.decode("#2c2c2c"); // dark gray panels
    public static final Color ACCENT = Color.decode("#bb86fc"); // purple for buttons
    public static final Color ACCENT_SECONDARY = Color.decode("#03dac6");
    public static final Color TEXT = Color.WHITE;
    public static final Color TEXT_SECONDARY = Color.decode("#b0b0b0"); // grayish text

    // Fonts
    public static final Font TITLE_FONT = new Font("Roboto", Font.BOLD, 20);
    public static final Font SUBTITLE_FONT = new Font("Roboto", Font.PLAIN, 16);
    public static final Font BODY_FONT = new Font("Roboto", Font.PLAIN, 14);
    public static final Font BUTTON_FONT = new Font("Roboto", Font.PLAIN, 14);

    private Theme() {
        // prevent instantiation
    }
}
