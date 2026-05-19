package quiz.ui;

import quiz.common.PlayerScore;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class ResultScreen extends JPanel {

    private JPanel podiumPanel;

    public ResultScreen() {
        setBackground(UITheme.BG_DARK);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(30, 40, 30, 40));
        buildUI();
    }

    private void buildUI() {

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));

        JLabel trophy = new JLabel("🏆", SwingConstants.CENTER);
        trophy.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        trophy.setAlignmentX(CENTER_ALIGNMENT);

        JLabel title = new JLabel("RANKING FINAL", SwingConstants.CENTER);
        title.setFont(UITheme.FONT_TITLE);
        title.setForeground(UITheme.GOLD);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Quiz Multiplayer · Sistemas Distribuídos", SwingConstants.CENTER);
        sub.setFont(UITheme.FONT_SMALL);
        sub.setForeground(UITheme.TEXT_MUTED);
        sub.setAlignmentX(CENTER_ALIGNMENT);

        top.add(trophy);
        top.add(Box.createVerticalStrut(8));
        top.add(title);
        top.add(sub);

        podiumPanel = new JPanel(new GridBagLayout());
        podiumPanel.setOpaque(false);

        add(top,         BorderLayout.NORTH);
        add(podiumPanel, BorderLayout.CENTER);
    }

    public void showRanking(List<PlayerScore> ranking) {
        SwingUtilities.invokeLater(() -> {
            podiumPanel.removeAll();

            int[]    displayOrder = {1, 0, 2};
            int[]    heights      = {180, 220, 150};
            Color[]  colors       = {UITheme.SILVER, UITheme.GOLD, UITheme.BRONZE};
            String[] medals       = {"🥈", "🥇", "🥉"};

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets    = new Insets(0, 12, 0, 12);
            gbc.anchor    = GridBagConstraints.SOUTH;
            gbc.gridwidth = 1;

            for (int col = 0; col < 3; col++) {
                int rank = displayOrder[col];

                if (rank >= ranking.size()) {
                    gbc.gridx = col;
                    podiumPanel.add(Box.createRigidArea(new Dimension(160, heights[col])), gbc);
                    continue;
                }

                PlayerScore ps   = ranking.get(rank);
                JPanel      card = buildPodiumCard(ps, colors[col], medals[col], heights[col]);
                gbc.gridx = col;
                podiumPanel.add(card, gbc);
            }

            podiumPanel.revalidate();
            podiumPanel.repaint();
        });
    }

    private JPanel buildPodiumCard(PlayerScore ps, Color accent, String medal, int height) {
        JPanel outer = new JPanel();
        outer.setOpaque(false);
        outer.setLayout(new BoxLayout(outer, BoxLayout.Y_AXIS));

        JLabel medalLbl = new JLabel(medal, SwingConstants.CENTER);
        medalLbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        medalLbl.setAlignmentX(CENTER_ALIGNMENT);

        JLabel avatarLbl = new JLabel(ps.getPlayer().getAvatar(), SwingConstants.CENTER);
        avatarLbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 30));
        avatarLbl.setAlignmentX(CENTER_ALIGNMENT);

        JLabel nameLbl = new JLabel(ps.getPlayer().getName(), SwingConstants.CENTER);
        nameLbl.setFont(UITheme.FONT_HEADING);
        nameLbl.setForeground(UITheme.TEXT_PRIMARY);
        nameLbl.setAlignmentX(CENTER_ALIGNMENT);

        JLabel scoreLbl = new JLabel(ps.getScore() + " pts", SwingConstants.CENTER);
        scoreLbl.setFont(UITheme.FONT_SCORE);
        scoreLbl.setForeground(accent);
        scoreLbl.setAlignmentX(CENTER_ALIGNMENT);

        JLabel correctLbl = new JLabel(ps.getCorrectAnswers() + " acertos", SwingConstants.CENTER);
        correctLbl.setFont(UITheme.FONT_SMALL);
        correctLbl.setForeground(UITheme.TEXT_MUTED);
        correctLbl.setAlignmentX(CENTER_ALIGNMENT);

        RoundedPanel podiumBlock = new RoundedPanel(UITheme.BG_CARD, accent, 10);
        podiumBlock.setLayout(new BoxLayout(podiumBlock, BoxLayout.Y_AXIS));
        podiumBlock.setBorder(new EmptyBorder(16, 20, 16, 20));
        podiumBlock.setPreferredSize(new Dimension(160, height));
        podiumBlock.setMaximumSize(new Dimension(160, height));
        podiumBlock.setAlignmentX(CENTER_ALIGNMENT);

        podiumBlock.add(Box.createVerticalGlue());
        podiumBlock.add(avatarLbl);
        podiumBlock.add(Box.createVerticalStrut(6));
        podiumBlock.add(nameLbl);
        podiumBlock.add(Box.createVerticalStrut(4));
        podiumBlock.add(scoreLbl);
        podiumBlock.add(correctLbl);
        podiumBlock.add(Box.createVerticalGlue());

        outer.add(medalLbl);
        outer.add(Box.createVerticalStrut(8));
        outer.add(podiumBlock);

        return outer;
    }
}