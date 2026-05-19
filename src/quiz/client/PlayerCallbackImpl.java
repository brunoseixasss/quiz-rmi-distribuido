package quiz.client;

import quiz.common.*;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class PlayerCallbackImpl extends UnicastRemoteObject implements PlayerCallback {

    private static final long serialVersionUID = 1L;

    public interface GameEventListener {
        void onPlayerJoined(PlayerInfo player);
        void onPlayerLeft(String playerId);
        void onGameStarting(int countdown);
        void onNewQuestion(Question question, int questionNumber, int totalQuestions, int timeLimit);
        void onTimeUp(String correctAnswer, List<PlayerScore> scores);
        void onGameOver(List<PlayerScore> finalRanking);
        void onScoreUpdate(List<PlayerScore> scores);
        void onMessage(String message);
    }

    private final GameEventListener listener;

    public PlayerCallbackImpl(GameEventListener listener) throws RemoteException {
        super();
        this.listener = listener;
    }

    @Override public void onPlayerJoined(PlayerInfo player) throws RemoteException {
        listener.onPlayerJoined(player);
    }

    @Override public void onPlayerLeft(String playerId) throws RemoteException {
        listener.onPlayerLeft(playerId);
    }

    @Override public void onGameStarting(int countdown) throws RemoteException {
        listener.onGameStarting(countdown);
    }

    @Override public void onNewQuestion(Question question, int questionNumber,
                                        int totalQuestions, int timeLimit) throws RemoteException {
        listener.onNewQuestion(question, questionNumber, totalQuestions, timeLimit);
    }

    @Override public void onTimeUp(String correctAnswer, List<PlayerScore> scores)
            throws RemoteException {
        listener.onTimeUp(correctAnswer, scores);
    }

    @Override public void onGameOver(List<PlayerScore> finalRanking) throws RemoteException {
        listener.onGameOver(finalRanking);
    }

    @Override public void onScoreUpdate(List<PlayerScore> scores) throws RemoteException {
        listener.onScoreUpdate(scores);
    }

    @Override public void onMessage(String message) throws RemoteException {
        listener.onMessage(message);
    }
}