package quiz.server;

import quiz.common.*;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Logger;

public class QuizServiceImpl extends UnicastRemoteObject implements QuizService {

    private static final long serialVersionUID = 1L;
    private static final Logger LOG = Logger.getLogger(QuizServiceImpl.class.getName());

    private static final int MIN_PLAYERS     = 2;
    private static final int MAX_PLAYERS     = 3;
    private static final int TOTAL_QUESTIONS = 10;
    private static final int SECONDS_PER_Q   = 20;
    private static final int POINTS_CORRECT  = 100;
    private static final int STARTING_COUNTDOWN = 5;

    private GameState.Phase phase = GameState.Phase.WAITING;
    private final Map<String, PlayerInfo>     players   = new LinkedHashMap<>();
    private final Map<String, PlayerCallback> callbacks = new HashMap<>();
    private final Map<String, PlayerScore>    scores    = new LinkedHashMap<>();
    private final Map<String, Boolean>        answered  = new HashMap<>();

    private List<Question> questions;
    private int currentQuestionIndex = -1;
    private final AtomicInteger idCounter = new AtomicInteger(1);

    private ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
    private ScheduledFuture<?> timerTask;

    protected QuizServiceImpl() throws RemoteException { super(); }

    @Override
    public synchronized String registerPlayer(String name, String avatar, PlayerCallback callback)
            throws RemoteException {

        if (phase != GameState.Phase.WAITING) return null;
        if (players.size() >= MAX_PLAYERS)    return null;

        String playerId = "P" + idCounter.getAndIncrement();
        PlayerInfo info = new PlayerInfo(playerId, name, avatar);
        players.put(playerId, info);
        callbacks.put(playerId, callback);
        scores.put(playerId, new PlayerScore(info));

        LOG.info("Jogador registrado: " + name + " (" + playerId + ")");

        broadcastExcept(playerId, cb -> cb.onPlayerJoined(info));

        if (players.size() >= MIN_PLAYERS) {
            scheduleGameStart();
        } else {
            broadcast(cb -> cb.onMessage(
                "Aguardando jogadores... (" + players.size() + "/" + MIN_PLAYERS + " mínimo)"
            ));
        }

        return playerId;
    }

    @Override
    public synchronized List<PlayerInfo> getConnectedPlayers() {
        return new ArrayList<>(players.values());
    }

    @Override
    public synchronized GameState getGameState() {
        return new GameState(phase, players.size(), currentQuestionIndex + 1, TOTAL_QUESTIONS);
    }

    @Override
    public synchronized List<PlayerScore> getRanking() {
        List<PlayerScore> ranking = new ArrayList<>(scores.values());
        ranking.sort((a, b) -> b.getScore() - a.getScore());
        for (int i = 0; i < ranking.size(); i++) ranking.get(i).setPosition(i + 1);
        return ranking;
    }

    @Override
    public synchronized AnswerResult submitAnswer(String playerId, int answerIndex)
            throws RemoteException {

        if (phase != GameState.Phase.PLAYING)
            return new AnswerResult(false, 0, "Jogo não está em andamento.");

        if (answered.getOrDefault(playerId, false))
            return new AnswerResult(false, 0, "Você já respondeu esta pergunta!");

        Question q = questions.get(currentQuestionIndex);
        boolean correct = (answerIndex == q.getCorrectIndex());
        int points = 0;

        answered.put(playerId, true);

        if (correct) {
            points = POINTS_CORRECT;
            scores.get(playerId).addScore(points);
            LOG.info(players.get(playerId).getName() + " acertou! +" + points);
        }

        List<PlayerScore> current = getRanking();
        broadcast(cb -> cb.onScoreUpdate(current));

        if (allAnswered()) {
            cancelTimer();
            advanceQuestion();
        }

        return new AnswerResult(correct, points, q.getExplanation());
    }

    @Override
    public synchronized void disconnect(String playerId) throws RemoteException {
        if (!players.containsKey(playerId)) return;
        players.remove(playerId);
        callbacks.remove(playerId);
        scores.remove(playerId);
        answered.remove(playerId);
        LOG.info("Jogador desconectado: " + playerId);
        broadcast(cb -> cb.onPlayerLeft(playerId));
    }

    private void scheduleGameStart() {
        phase = GameState.Phase.STARTING;
        LOG.info("Iniciando contagem regressiva...");

        final int[] remaining = {STARTING_COUNTDOWN};
        scheduler.scheduleAtFixedRate(() -> {
            synchronized (QuizServiceImpl.this) {
                if (remaining[0] > 0) {
                    int r = remaining[0]--;
                    broadcast(cb -> cb.onGameStarting(r));
                } else {
                    startGame();
                }
            }
        }, 0, 1, TimeUnit.SECONDS);
    }

    private void startGame() {
        phase = GameState.Phase.PLAYING;
        questions = QuestionBank.getShuffled(TOTAL_QUESTIONS);
        currentQuestionIndex = -1;
        LOG.info("Jogo iniciado com " + players.size() + " jogadores!");
        advanceQuestion();
    }

    private void advanceQuestion() {
        currentQuestionIndex++;

        if (currentQuestionIndex >= questions.size()) {
            finishGame();
            return;
        }

        answered.clear();
        players.keySet().forEach(id -> answered.put(id, false));

        Question q = questions.get(currentQuestionIndex);
        int qNum  = currentQuestionIndex + 1;
        int total = questions.size();

        LOG.info("Enviando pergunta " + qNum + "/" + total);
        broadcast(cb -> cb.onNewQuestion(q, qNum, total, SECONDS_PER_Q));

        timerTask = scheduler.schedule(() -> {
            synchronized (QuizServiceImpl.this) {
                if (phase == GameState.Phase.PLAYING &&
                        currentQuestionIndex == qNum - 1) {
                    Question curr = questions.get(currentQuestionIndex);
                    List<PlayerScore> s = getRanking();
                    broadcast(cb -> cb.onTimeUp(curr.getCorrectAnswer(), s));
                    scheduler.schedule(() -> {
                        synchronized (QuizServiceImpl.this) { advanceQuestion(); }
                    }, 2, TimeUnit.SECONDS);
                }
            }
        }, SECONDS_PER_Q, TimeUnit.SECONDS);
    }

    private void finishGame() {
        phase = GameState.Phase.FINISHED;
        List<PlayerScore> finalRanking = getRanking();
        LOG.info("Jogo encerrado! Vencedor: " + finalRanking.get(0).getPlayer().getName());
        broadcast(cb -> cb.onGameOver(finalRanking));
        scheduler.shutdown();
    }

    private boolean allAnswered() {
        return answered.values().stream().allMatch(v -> v);
    }

    private void cancelTimer() {
        if (timerTask != null && !timerTask.isDone()) timerTask.cancel(false);
    }

    @FunctionalInterface
    interface CallbackAction {
        void execute(PlayerCallback cb) throws RemoteException;
    }

    private void broadcast(CallbackAction action) {
        List<String> dead = new ArrayList<>();
        for (Map.Entry<String, PlayerCallback> e : callbacks.entrySet()) {
            try {
                action.execute(e.getValue());
            } catch (RemoteException ex) {
                LOG.warning("Callback falhou para " + e.getKey() + " — removendo.");
                dead.add(e.getKey());
            }
        }
        dead.forEach(id -> {
            players.remove(id);
            callbacks.remove(id);
            scores.remove(id);
            answered.remove(id);
        });
    }

    private void broadcastExcept(String excludeId, CallbackAction action) {
        List<String> dead = new ArrayList<>();
        for (Map.Entry<String, PlayerCallback> e : callbacks.entrySet()) {
            if (e.getKey().equals(excludeId)) continue;
            try {
                action.execute(e.getValue());
            } catch (RemoteException ex) {
                dead.add(e.getKey());
            }
        }
        dead.forEach(id -> { players.remove(id); callbacks.remove(id); });
    }
}