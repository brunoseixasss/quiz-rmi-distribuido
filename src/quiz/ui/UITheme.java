package quiz.ui;

import java.awt.*;

public final class UITheme {

    private UITheme() {}

    public static final Color BG_DARK       = new Color(10,  12,  26);
    public static final Color BG_CARD       = new Color(20,  25,  50);
    public static final Color BG_FIELD      = new Color(15,  18,  38);
    public static final Color ACCENT        = new Color(82, 130, 255);
    public static final Color ACCENT_BRIGHT = new Color(120, 170, 255);
    public static final Color NEON_GREEN    = new Color(57, 255, 120);
    public static final Color NEON_YELLOW   = new Color(255, 230, 50);
    public static final Color NEON_RED      = new Color(255,  70,  70);
    public static final Color TEXT_PRIMARY  = new Color(220, 230, 255);
    public static final Color TEXT_MUTED    = new Color(100, 120, 170);
    public static final Color BORDER        = new Color(40,  55, 100);
    public static final Color GOLD          = new Color(255, 200,  50);
    public static final Color SILVER        = new Color(192, 192, 192);
    public static final Color BRONZE        = new Color(205, 127,  50);

    public static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD,  28);
    public static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD,  18);
    public static final Font FONT_BODY    = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FONT_SMALL   = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_MONO    = new Font("Consolas",  Font.BOLD,  16);
    public static final Font FONT_TIMER   = new Font("Segoe UI", Font.BOLD,  36);
    public static final Font FONT_SCORE   = new Font("Segoe UI", Font.BOLD,  22);

    public static final int WINDOW_W = 900;
    public static final int WINDOW_H = 650;
    public static final int ARC      = 12;

    public static final String[] AVATARS = {"🤖", "👾", "🧠", "⚡", "🔥", "🌐", "💻", "🛸"};
}