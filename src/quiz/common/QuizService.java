package quiz.common;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface QuizService extends Remote {

    String registerPlayer(String name, String avatar, PlayerCallback callback)
            throws RemoteException;

    List<PlayerInfo> getConnectedPlayers() throws RemoteException;

    GameState getGameState() throws RemoteException;

    AnswerResult submitAnswer(String playerId, int answerIndex) throws RemoteException;

    List<PlayerScore> getRanking() throws RemoteException;

    void disconnect(String playerId) throws RemoteException;
}