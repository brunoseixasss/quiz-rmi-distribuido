package quiz.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class StyledButton extends JButton {

    private Color normalBg;
    private Color hoverBg;
    private Color borderColor;
    private boolean hovered  = false;
    private boolean selected = false;

    public StyledButton(String text, Color bg, Color border) {
        super(text);
        this.normalBg    = bg;
        this.hoverBg     = bg.brighter();
        this.borderColor = border;
        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setFont(UITheme.FONT_BODY);
        setForeground(UITheme.TEXT_PRIMARY);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
            @Override public void mouseExited (MouseEvent e) { hovered = false; repaint(); }
        });
    }

    public StyledButton(String text) {
        this(text, UITheme.ACCENT, UITheme.ACCENT_BRIGHT);
    }

    public void setSelected(boolean s) {
        this.selected = s;
        repaint();
    }

    public void setBgColor(Color c) {
        this.normalBg = c;
        this.hoverBg  = c.brighter();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color bg = (selected || hovered) ? hoverBg : normalBg;
        g2.setColor(bg);
        g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), UITheme.ARC, UITheme.ARC));

        if (selected || hovered) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(2f));
            g2.draw(new RoundRectangle2D.Float(1, 1, getWidth() - 2, getHeight() - 2, UITheme.ARC, UITheme.ARC));
        }

        g2.dispose();
        super.paintComponent(g);
    }
}