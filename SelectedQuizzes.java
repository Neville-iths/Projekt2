import java.util.ArrayList;
import java.util.List;

public class SelectedQuizzes {
    private Quizzes quizzes;
    
    // Constructor - creates a new Quizzes object
    public SelectedQuizzes() {
        quizzes = new Quizzes();
    }
    
    // Get random questions from a category using enum
    // Now accepts Category enum instead of String - safer!
    public List<Quizzes.Question> getSelectedQuizzes(Category category, int numberOfQuizzes) {
        // Step 1: Convert enum to String for Quizzes class
        // Use getDisplayName() to get the category name
        String categoryName = category.getDisplayName();
        
        // Step 2: Get all questions from the category (already in random order)
        List<Quizzes.Question> allQuestions = quizzes.getQuestionsByCategory(categoryName);
        
        // Step 3: If we ask for more questions than available, return all
        if (numberOfQuizzes >= allQuestions.size()) {
            return allQuestions;
        }
        
        // Step 4: Take only the number of questions we need
        List<Quizzes.Question> selected = new ArrayList<>();
        for (int i = 0; i < numberOfQuizzes; i++) {
            selected.add(allQuestions.get(i));
        }
        
        return selected;
    }
    
    // Check how many questions are available in a category using enum
    public int getAvailableQuestionsCount(Category category) {
        // Convert enum to String
        String categoryName = category.getDisplayName();
        List<Quizzes.Question> questions = quizzes.getQuestionsByCategory(categoryName);
        return questions.size();
    }
}
