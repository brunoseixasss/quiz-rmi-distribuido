package quiz.common;

import java.io.Serializable;

public class GameState implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Phase { WAITING, STARTING, PLAYING, FINISHED }

    private final Phase phase;
    private final int connectedPlayers;
    private final int currentQuestion;
    private final int totalQuestions;

    public GameState(Phase phase, int connectedPlayers, int currentQuestion, int totalQuestions) {
        this.phase = phase;
        this.connectedPlayers = connectedPlayers;
        this.currentQuestion = currentQuestion;
        this.totalQuestions = totalQuestions;
    }

    public Phase getPhase()          { return phase; }
    public int getConnectedPlayers() { return connectedPlayers; }
    public int getCurrentQuestion()  { return currentQuestion; }
    public int getTotalQuestions()   { return totalQuestions; }
}