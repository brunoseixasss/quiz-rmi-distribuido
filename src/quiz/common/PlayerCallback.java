package quiz.common;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface PlayerCallback extends Remote {

    void onPlayerJoined(PlayerInfo player) throws RemoteException;

    void onPlayerLeft(String playerId) throws RemoteException;

    void onGameStarting(int countdown) throws RemoteException;

    void onNewQuestion(Question question, int questionNumber, int totalQuestions, int timeLimit)
            throws RemoteException;

    void onTimeUp(String correctAnswer, List<PlayerScore> scores) throws RemoteException;

    void onGameOver(List<PlayerScore> finalRanking) throws RemoteException;

    void onScoreUpdate(List<PlayerScore> scores) throws RemoteException;

    void onMessage(String message) throws RemoteException;
}