import java.util.ArrayList;
import java.util.List;

public class SelectedQuizzes {
    private Quizzes quizzes;
    
    // Constructor - creates a new Quizzes object
    public SelectedQuizzes() {
        quizzes = new Quizzes();
    }
    
    // Get random questions from a category
    // Example: getSelectedQuizzes("Programming", 3) returns 3 random programming questions
    public List<Quizzes.Question> getSelectedQuizzes(String category, int numberOfQuizzes) {
        // Step 1: Get all questions from the category (already in random order)
        List<Quizzes.Question> allQuestions = quizzes.getQuestionsByCategory(category);
        
        // Step 2: If we ask for more questions than available, return all
        if (numberOfQuizzes >= allQuestions.size()) {
            return allQuestions;
        }
        
        // Step 3: Take only the number of questions we need
        List<Quizzes.Question> selected = new ArrayList<>();
        for (int i = 0; i < numberOfQuizzes; i++) {
            selected.add(allQuestions.get(i));
        }
        
        return selected;
    }
    
    // Check how many questions are available in a category
    public int getAvailableQuestionsCount(String category) {
        List<Quizzes.Question> questions = quizzes.getQuestionsByCategory(category);
        return questions.size();
    }
}
