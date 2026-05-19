package quiz.common;

import java.io.Serializable;
import java.util.List;

public class Question implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String text;
    private final List<String> options;
    private final int correctIndex;
    private final String explanation;

    public Question(String text, List<String> options, int correctIndex, String explanation) {
        this.text = text;
        this.options = options;
        this.correctIndex = correctIndex;
        this.explanation = explanation;
    }

    public String getText()          { return text; }
    public List<String> getOptions() { return options; }
    public int getCorrectIndex()     { return correctIndex; }
    public String getExplanation()   { return explanation; }
    public String getCorrectAnswer() { return options.get(correctIndex); }
}