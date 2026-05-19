package quiz.common;

import java.io.Serializable;

public class PlayerScore implements Serializable {
    private static final long serialVersionUID = 1L;

    private final PlayerInfo player;
    private int score;
    private int correctAnswers;
    private int position;

    public PlayerScore(PlayerInfo player) {
        this.player = player;
        this.score = 0;
        this.correctAnswers = 0;
    }

    public void addScore(int points) {
        this.score += points;
        this.correctAnswers++;
    }

    public PlayerInfo getPlayer()    { return player; }
    public int getScore()            { return score; }
    public int getCorrectAnswers()   { return correctAnswers; }
    public int getPosition()         { return position; }
    public void setPosition(int pos) { this.position = pos; }
}