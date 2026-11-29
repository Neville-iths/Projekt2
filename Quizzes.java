import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Quizzes {

    // Inner class representing a single quiz question
    public static class Question {
        private final String category;
        private final String questionText;
        private final List<String> options;
        private final String correctAnswer;

        public Question(String category, String questionText, List<String> options, String correctAnswer) {
            this.category = category;
            this.questionText = questionText;
            this.options = new ArrayList<>(options);
            this.correctAnswer = correctAnswer;
        }

        public String getCategory() {
            return category;
        }

        public String getQuestionText() {
            return questionText;
        }

        // Returns a shuffled copy of the answer options
        public List<String> getShuffledOptions() {
            List<String> shuffled = new ArrayList<>(options);
            Collections.shuffle(shuffled);
            return shuffled;
        }

        public String getCorrectAnswer() {
            return correctAnswer;
        }
    }

    private final List<Question> allQuestions = new ArrayList<>();

    public Quizzes() {
        loadQuestions();
    }

    private void loadQuestions() {
        // IN PROGRESS
    }
}