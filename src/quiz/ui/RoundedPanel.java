package quiz.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class RoundedPanel extends JPanel {

    private Color bgColor;
    private Color borderColor;
    private int arc;

    public RoundedPanel(Color bg, Color border, int arc) {
        this.bgColor = bg;
        this.borderColor = border;
        this.arc = arc;
        setOpaque(false);
    }

    public RoundedPanel(Color bg) {
        this(bg, UITheme.BORDER, UITheme.ARC);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(bgColor);
        g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), arc, arc));

        if (borderColor != null) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(1.5f));
            g2.draw(new RoundRectangle2D.Float(0.75f, 0.75f, getWidth() - 1.5f, getHeight() - 1.5f, arc, arc));
        }

        g2.dispose();
        super.paintComponent(g);
    }

    public void setBgColor(Color c) {
        this.bgColor = c;
        repaint();
    }
}