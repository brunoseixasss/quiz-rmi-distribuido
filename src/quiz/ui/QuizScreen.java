package quiz.ui;

import quiz.common.PlayerScore;
import quiz.common.Question;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class QuizScreen extends JPanel {

    // Header
    private JLabel questionCounter;
    private JLabel timerLabel;
    private Timer  timerClock;
    private int    timeLeft;

    private JLabel questionText;

    private StyledButton[] optionBtns;
    private boolean answered = false;

    private JLabel feedbackLabel;
    private JLabel explanationLabel;

    private JPanel scorePanel;

    private Consumer<Integer> onAnswer;

    public QuizScreen(Consumer<Integer> onAnswer) {
        this.onAnswer = onAnswer;
        setBackground(UITheme.BG_DARK);
        setLayout(new BorderLayout(16, 0));
        setBorder(new EmptyBorder(20, 24, 20, 24));
        buildUI();
    }

    private void buildUI() {

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        JPanel header = new JPanel(new BorderLayout(0, 6));
        header.setOpaque(false);

        questionCounter = new JLabel("Pergunta 1 / 10");
        questionCounter.setFont(UITheme.FONT_SMALL);
        questionCounter.setForeground(UITheme.TEXT_MUTED);

        timerLabel = new JLabel("20", SwingConstants.RIGHT);
        timerLabel.setFont(UITheme.FONT_TIMER);
        timerLabel.setForeground(UITheme.NEON_GREEN);

        header.add(questionCounter, BorderLayout.WEST);
        header.add(timerLabel,      BorderLayout.EAST);

        questionText = new JLabel("<html><div style='width:460px; line-height:1.4'>...</div></html>");
        questionText.setFont(UITheme.FONT_HEADING);
        questionText.setForeground(UITheme.TEXT_PRIMARY);
        questionText.setBorder(new EmptyBorder(16, 0, 16, 0));
        questionText.setAlignmentX(LEFT_ALIGNMENT);

        JPanel optPanel = new JPanel();
        optPanel.setOpaque(false);
        optPanel.setLayout(new BoxLayout(optPanel, BoxLayout.Y_AXIS));
        optPanel.setAlignmentX(LEFT_ALIGNMENT);

        optionBtns = new StyledButton[4];
        String[] labels = {"A", "B", "C", "D"};
        for (int i = 0; i < 4; i++) {
            final int idx = i;
            StyledButton btn = new StyledButton(labels[i] + ".  ", UITheme.BG_CARD, UITheme.ACCENT);
            btn.setFont(UITheme.FONT_BODY);
            btn.setHorizontalAlignment(SwingConstants.LEFT);
            btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));
            btn.setAlignmentX(LEFT_ALIGNMENT);
            btn.addActionListener(e -> handleAnswer(idx));
            optionBtns[i] = btn;
            optPanel.add(btn);
            optPanel.add(Box.createVerticalStrut(10));
        }

        feedbackLabel = new JLabel("", SwingConstants.CENTER);
        feedbackLabel.setFont(UITheme.FONT_HEADING);
        feedbackLabel.setAlignmentX(CENTER_ALIGNMENT);

        explanationLabel = new JLabel(
            "<html><div style='width:460px; text-align:center'></div></html>",
            SwingConstants.CENTER);
        explanationLabel.setFont(UITheme.FONT_SMALL);
        explanationLabel.setForeground(UITheme.TEXT_MUTED);
        explanationLabel.setAlignmentX(CENTER_ALIGNMENT);

        left.add(header);
        left.add(Box.createVerticalStrut(4));
        left.add(questionText);
        left.add(optPanel);
        left.add(Box.createVerticalStrut(14));
        left.add(feedbackLabel);
        left.add(Box.createVerticalStrut(6));
        left.add(explanationLabel);

        scorePanel = new JPanel();
        scorePanel.setOpaque(false);
        scorePanel.setLayout(new BoxLayout(scorePanel, BoxLayout.Y_AXIS));
        scorePanel.setPreferredSize(new Dimension(200, 400));

        JLabel scoreLbl = new JLabel("PLACAR AO VIVO");
        scoreLbl.setFont(UITheme.FONT_SMALL);
        scoreLbl.setForeground(UITheme.TEXT_MUTED);
        scoreLbl.setAlignmentX(CENTER_ALIGNMENT);

        scorePanel.add(scoreLbl);
        scorePanel.add(Box.createVerticalStrut(12));

        add(left,       BorderLayout.CENTER);
        add(scorePanel, BorderLayout.EAST);
    }

    public void showQuestion(Question q, int num, int total, int timeLimit) {
        SwingUtilities.invokeLater(() -> {
            answered = false;
            feedbackLabel.setText("");
            explanationLabel.setText("");

            questionCounter.setText("Pergunta " + num + " / " + total);
            questionText.setText(
                "<html><div style='width:460px; line-height:1.5'>" + q.getText() + "</div></html>");

            String[] labels = {"A", "B", "C", "D"};
            List<String> opts = q.getOptions();
            for (int i = 0; i < optionBtns.length; i++) {
                optionBtns[i].setText(labels[i] + ".  " + (i < opts.size() ? opts.get(i) : ""));
                optionBtns[i].setEnabled(true);
                optionBtns[i].setBgColor(UITheme.BG_CARD);
                optionBtns[i].setSelected(false);
                optionBtns[i].setForeground(UITheme.TEXT_PRIMARY);
            }

            startTimer(timeLimit);
        });
    }

    private void handleAnswer(int idx) {
        if (answered) return;
        answered = true;
        stopTimer();
        for (StyledButton b : optionBtns) b.setEnabled(false);
        optionBtns[idx].setSelected(true);
        onAnswer.accept(idx);
    }

    public void showFeedback(boolean correct, String explanation) {
        SwingUtilities.invokeLater(() -> {
            if (correct) {
                feedbackLabel.setText("✓ CORRETO!  +100 pts");
                feedbackLabel.setForeground(UITheme.NEON_GREEN);
            } else {
                feedbackLabel.setText("✗ Incorreto");
                feedbackLabel.setForeground(UITheme.NEON_RED);
            }
            explanationLabel.setText(
                "<html><div style='width:460px; text-align:center'>" + explanation + "</div></html>");
        });
    }

    public void showTimeUp(String correctAnswer) {
        SwingUtilities.invokeLater(() -> {
            stopTimer();
            for (StyledButton b : optionBtns) b.setEnabled(false);
            feedbackLabel.setText("⏱ Tempo esgotado!");
            feedbackLabel.setForeground(UITheme.NEON_YELLOW);
            explanationLabel.setText(
                "<html><div style='width:460px; text-align:center'>Resposta correta: <b>"
                + correctAnswer + "</b></div></html>");
        });
    }

    public void updateScores(List<PlayerScore> scores) {
        SwingUtilities.invokeLater(() -> {
            while (scorePanel.getComponentCount() > 2) {
                scorePanel.remove(scorePanel.getComponentCount() - 1);
            }

            Color[] rankColors = {UITheme.GOLD, UITheme.SILVER, UITheme.BRONZE};

            for (int i = 0; i < scores.size(); i++) {
                PlayerScore ps = scores.get(i);
                RoundedPanel row = new RoundedPanel(UITheme.BG_CARD, UITheme.BORDER, 8);
                row.setLayout(new BorderLayout(8, 0));
                row.setBorder(new EmptyBorder(10, 12, 10, 12));
                row.setMaximumSize(new Dimension(190, 64));
                row.setAlignmentX(CENTER_ALIGNMENT);

                JLabel rankLbl = new JLabel("#" + (i + 1));
                rankLbl.setFont(UITheme.FONT_HEADING);
                rankLbl.setForeground(i < 3 ? rankColors[i] : UITheme.TEXT_MUTED);

                JPanel info = new JPanel(new GridLayout(2, 1));
                info.setOpaque(false);

                JLabel nameLbl = new JLabel(ps.getPlayer().toString());
                nameLbl.setFont(UITheme.FONT_SMALL);
                nameLbl.setForeground(UITheme.TEXT_PRIMARY);

                JLabel ptLbl = new JLabel(ps.getScore() + " pts");
                ptLbl.setFont(UITheme.FONT_BODY);
                ptLbl.setForeground(UITheme.ACCENT_BRIGHT);

                info.add(nameLbl);
                info.add(ptLbl);

                row.add(rankLbl, BorderLayout.WEST);
                row.add(info,    BorderLayout.CENTER);

                scorePanel.add(row);
                scorePanel.add(Box.createVerticalStrut(8));
            }

            scorePanel.revalidate();
            scorePanel.repaint();
        });
    }

    private void startTimer(int seconds) {
        stopTimer();
        timeLeft = seconds;
        updateTimerUI();
        timerClock = new Timer(1000, e -> {
            timeLeft--;
            updateTimerUI();
            if (timeLeft <= 0) stopTimer();
        });
        timerClock.start();
    }

    private void updateTimerUI() {
        timerLabel.setText(String.valueOf(timeLeft));
        if      (timeLeft > 10) timerLabel.setForeground(UITheme.NEON_GREEN);
        else if (timeLeft > 5)  timerLabel.setForeground(UITheme.NEON_YELLOW);
        else                    timerLabel.setForeground(UITheme.NEON_RED);
    }

    private void stopTimer() {
        if (timerClock != null) { timerClock.stop(); timerClock = null; }
    }
}