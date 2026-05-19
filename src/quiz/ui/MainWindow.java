package quiz.ui;

import quiz.client.*;
import quiz.common.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.logging.Logger;

public class MainWindow extends JFrame implements PlayerCallbackImpl.GameEventListener {

    private static final Logger LOG = Logger.getLogger(MainWindow.class.getName());

    private final CardLayout  cards = new CardLayout();
    private final JPanel      root  = new JPanel(cards);
    private LoginScreen   loginScreen;
    private WaitingScreen waitingScreen;
    private QuizScreen    quizScreen;
    private ResultScreen  resultScreen;

    private final QuizClient client = new QuizClient();

    public MainWindow() {
        super("Quiz Multiplayer — Sistemas Distribuídos");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setSize(UITheme.WINDOW_W, UITheme.WINDOW_H);
        setMinimumSize(new Dimension(760, 560));
        setLocationRelativeTo(null);
        setResizable(true);

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                client.disconnect();
                System.exit(0);
            }
        });

        buildScreens();
        add(root);
        showScreen("login");
    }

    private void buildScreens() {
        loginScreen   = new LoginScreen(this::handleConnect);
        waitingScreen = new WaitingScreen();
        quizScreen    = new QuizScreen(this::handleAnswer);
        resultScreen  = new ResultScreen();

        root.add(loginScreen,   "login");
        root.add(waitingScreen, "waiting");
        root.add(quizScreen,    "quiz");
        root.add(resultScreen,  "result");
    }

    private void showScreen(String name) {
        SwingUtilities.invokeLater(() -> cards.show(root, name));
    }

    private void handleConnect(String nameWithAvatar, String host) {
        new Thread(() -> {
            try {
                client.connect(host, 1099);

                String[] parts = nameWithAvatar.split(" ");
                String avatar  = parts[parts.length - 1];
                String name    = nameWithAvatar.substring(
                                    0, nameWithAvatar.lastIndexOf(" ")).trim();

                String playerId = client.register(name, avatar, this);

                if (playerId == null) {
                    showError("Sala cheia ou partida em andamento.\nTente novamente mais tarde.");
                    loginScreen.resetConnectButton();
                    return;
                }

                LOG.info("Registrado como " + playerId);

                List<PlayerInfo> connected = client.getConnectedPlayers();
                waitingScreen.updatePlayers(connected);
                waitingScreen.setStatus("Conectado! Aguardando outros jogadores...");
                showScreen("waiting");

            } catch (Exception ex) {
                LOG.warning("Erro de conexão: " + ex.getMessage());
                showError("Não foi possível conectar ao servidor.\n\n" +
                          "Verifique:\n" +
                          "• O servidor está em execução?\n" +
                          "• O endereço está correto?");
                loginScreen.resetConnectButton();
            }
        }, "connect-thread").start();
    }

    private void handleAnswer(int idx) {
        new Thread(() -> {
            try {
                AnswerResult result = client.submitAnswer(idx);
                quizScreen.showFeedback(result.isCorrect(), result.getExplanation());
            } catch (Exception e) {
                LOG.warning("Erro ao enviar resposta: " + e.getMessage());
            }
        }, "answer-thread").start();
    }

    @Override
    public void onPlayerJoined(PlayerInfo player) {
        try {
            List<PlayerInfo> players = client.getConnectedPlayers();
            waitingScreen.updatePlayers(players);
            waitingScreen.setStatus(player.toString() + " entrou na sala!");
        } catch (Exception ignored) {}
    }

    @Override
    public void onPlayerLeft(String playerId) {
        try {
            List<PlayerInfo> players = client.getConnectedPlayers();
            waitingScreen.updatePlayers(players);
            waitingScreen.setStatus("Um jogador saiu da sala.");
        } catch (Exception ignored) {}
    }

    @Override
    public void onGameStarting(int countdown) {
        waitingScreen.showCountdown(countdown);
    }

    @Override
    public void onNewQuestion(Question q, int num, int total, int timeLimit) {
        showScreen("quiz");
        quizScreen.showQuestion(q, num, total, timeLimit);
    }

    @Override
    public void onTimeUp(String correctAnswer, List<PlayerScore> scores) {
        quizScreen.showTimeUp(correctAnswer);
        quizScreen.updateScores(scores);
    }

    @Override
    public void onGameOver(List<PlayerScore> finalRanking) {
        resultScreen.showRanking(finalRanking);
        showScreen("result");
    }

    @Override
    public void onScoreUpdate(List<PlayerScore> scores) {
        quizScreen.updateScores(scores);
    }

    @Override
    public void onMessage(String message) {
        SwingUtilities.invokeLater(() -> waitingScreen.setStatus(message));
    }

    private void showError(String msg) {
        SwingUtilities.invokeLater(() ->
            JOptionPane.showMessageDialog(this, msg, "Erro", JOptionPane.ERROR_MESSAGE));
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            UIManager.put("Panel.background",          UITheme.BG_DARK);
            UIManager.put("OptionPane.background",     UITheme.BG_CARD);
            UIManager.put("OptionPane.messageForeground", UITheme.TEXT_PRIMARY);
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}