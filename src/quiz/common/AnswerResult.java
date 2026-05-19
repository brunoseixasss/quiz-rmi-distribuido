package quiz.common;

import java.io.Serializable;

public class AnswerResult implements Serializable {
    private static final long serialVersionUID = 1L;

    private final boolean correct;
    private final int pointsEarned;
    private final String explanation;

    public AnswerResult(boolean correct, int pointsEarned, String explanation) {
        this.correct = correct;
        this.pointsEarned = pointsEarned;
        this.explanation = explanation;
    }

    public boolean isCorrect()     { return correct; }
    public int getPointsEarned()   { return pointsEarned; }
    public String getExplanation() { return explanation; }
}