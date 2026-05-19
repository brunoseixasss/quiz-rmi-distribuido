package quiz.client;

import quiz.common.*;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;

public class QuizClient {

    private QuizService service;
    private String playerId;
    private PlayerCallbackImpl callback;

    public void connect(String host, int port) throws Exception {
        Registry registry = LocateRegistry.getRegistry(host, port);
        service = (QuizService) registry.lookup("QuizService");
    }

    public String register(String name, String avatar,
                           PlayerCallbackImpl.GameEventListener listener) throws Exception {
        callback = new PlayerCallbackImpl(listener);
        playerId = service.registerPlayer(name, avatar, callback);
        return playerId;
    }

    public AnswerResult submitAnswer(int answerIndex) throws Exception {
        return service.submitAnswer(playerId, answerIndex);
    }

    public List<PlayerScore> getRanking() throws Exception {
        return service.getRanking();
    }

    public List<PlayerInfo> getConnectedPlayers() throws Exception {
        return service.getConnectedPlayers();
    }

    public void disconnect() {
        try {
            if (service != null && playerId != null) {
                service.disconnect(playerId);
            }
        } catch (Exception ignored) {}
    }

    public boolean isConnected() { return service != null && playerId != null; }
    public String getPlayerId()  { return playerId; }
}