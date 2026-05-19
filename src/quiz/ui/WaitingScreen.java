package quiz.ui;

import quiz.common.PlayerInfo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class WaitingScreen extends JPanel {

    private JLabel statusLabel;
    private JPanel playersPanel;
    private JLabel countdownLabel;

    public WaitingScreen() {
        setBackground(UITheme.BG_DARK);
        setLayout(new GridBagLayout());
        buildUI();
    }

    private void buildUI() {
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setPreferredSize(new Dimension(600, 450));

        JLabel icon = new JLabel("🕹️", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        icon.setAlignmentX(CENTER_ALIGNMENT);

        JLabel title = new JLabel("SALA DE ESPERA", SwingConstants.CENTER);
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.ACCENT_BRIGHT);
        title.setAlignmentX(CENTER_ALIGNMENT);

        statusLabel = new JLabel("Aguardando jogadores...", SwingConstants.CENTER);
        statusLabel.setFont(UITheme.FONT_BODY);
        statusLabel.setForeground(UITheme.TEXT_MUTED);
        statusLabel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel playersTitle = new JLabel("JOGADORES CONECTADOS", SwingConstants.CENTER);
        playersTitle.setFont(UITheme.FONT_SMALL);
        playersTitle.setForeground(UITheme.TEXT_MUTED);
        playersTitle.setAlignmentX(CENTER_ALIGNMENT);

        playersPanel = new JPanel();
        playersPanel.setOpaque(false);
        playersPanel.setLayout(new BoxLayout(playersPanel, BoxLayout.Y_AXIS));
        playersPanel.setAlignmentX(CENTER_ALIGNMENT);

        countdownLabel = new JLabel("", SwingConstants.CENTER);
        countdownLabel.setFont(UITheme.FONT_TIMER);
        countdownLabel.setForeground(UITheme.NEON_GREEN);
        countdownLabel.setAlignmentX(CENTER_ALIGNMENT);
        countdownLabel.setVisible(false);

        JLabel dots = new JLabel("● ● ●", SwingConstants.CENTER);
        dots.setFont(UITheme.FONT_SMALL);
        dots.setForeground(UITheme.BORDER);
        dots.setAlignmentX(CENTER_ALIGNMENT);

        Timer dotsTimer = new Timer(600, null);
        final int[] dotState = {0};
        String[] dotFrames = {"●  ○  ○", "○  ●  ○", "○  ○  ●"};
        dotsTimer.addActionListener(e -> {
            dots.setForeground(UITheme.ACCENT);
            dots.setText(dotFrames[dotState[0]++ % 3]);
        });
        dotsTimer.start();

        center.add(icon);
        center.add(Box.createVerticalStrut(8));
        center.add(title);
        center.add(Box.createVerticalStrut(6));
        center.add(statusLabel);
        center.add(Box.createVerticalStrut(30));
        center.add(playersTitle);
        center.add(Box.createVerticalStrut(14));
        center.add(playersPanel);
        center.add(Box.createVerticalStrut(20));
        center.add(countdownLabel);
        center.add(Box.createVerticalStrut(16));
        center.add(dots);

        add(center);
    }

    public void updatePlayers(List<PlayerInfo> players) {
        SwingUtilities.invokeLater(() -> {
            playersPanel.removeAll();

            for (int i = 0; i < players.size(); i++) {
                PlayerInfo p = players.get(i);
                RoundedPanel row = new RoundedPanel(UITheme.BG_CARD, UITheme.BORDER, 8);
                row.setLayout(new FlowLayout(FlowLayout.CENTER, 12, 10));
                row.setMaximumSize(new Dimension(380, 52));
                row.setAlignmentX(CENTER_ALIGNMENT);

                JLabel slot = new JLabel("P" + (i + 1));
                slot.setFont(UITheme.FONT_SMALL);
                slot.setForeground(UITheme.ACCENT);

                JLabel avatar = new JLabel(p.getAvatar());
                avatar.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 22));

                JLabel name = new JLabel(p.getName());
                name.setFont(UITheme.FONT_HEADING);
                name.setForeground(UITheme.TEXT_PRIMARY);

                JLabel ready = new JLabel("✓ Conectado");
                ready.setFont(UITheme.FONT_SMALL);
                ready.setForeground(UITheme.NEON_GREEN);

                row.add(slot);
                row.add(avatar);
                row.add(name);
                row.add(ready);
                playersPanel.add(row);
                playersPanel.add(Box.createVerticalStrut(8));
            }

            for (int i = players.size(); i < 3; i++) {
                RoundedPanel empty = new RoundedPanel(new Color(15, 18, 38), UITheme.BORDER, 8);
                empty.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 12));
                empty.setMaximumSize(new Dimension(380, 52));
                empty.setAlignmentX(CENTER_ALIGNMENT);

                JLabel lbl = new JLabel("Aguardando Jogador " + (i + 1) + "...");
                lbl.setFont(UITheme.FONT_BODY);
                lbl.setForeground(UITheme.BORDER);
                empty.add(lbl);

                playersPanel.add(empty);
                playersPanel.add(Box.createVerticalStrut(8));
            }

            playersPanel.revalidate();
            playersPanel.repaint();
        });
    }

    public void setStatus(String msg) {
        SwingUtilities.invokeLater(() -> statusLabel.setText(msg));
    }

    public void showCountdown(int seconds) {
        SwingUtilities.invokeLater(() -> {
            countdownLabel.setVisible(true);
            countdownLabel.setText("Começando em " + seconds + "s...");
            statusLabel.setText("🚀 Todos os jogadores conectados!");
            statusLabel.setForeground(UITheme.NEON_GREEN);
        });
    }
}