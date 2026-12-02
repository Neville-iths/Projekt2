import java.util.List;
public class Main {

    public static void main(String arg[]){
        System.out.println("Hello wrold");
       // checkInputValidator();
        getSelectedQuizzes();
     
    }

    public static void checkInputValidator(){
        InputValidator validator = new InputValidator();
        // Create category array
        String[] categories = {"Animals", "Food", "Movies", "General Knowledge"};

        // Get player name
        String name = validator.checkPlayerName();
        System.out.println("Welcome, " + name + "!");

        // Get category
        int category = validator.checkCategory(categories);
        System.out.println("Selected category: " + categories[category]);

        // Get number of questions
        int questionCount = validator.checkQuestionCount(10);
        System.out.println("Number of questions: " + questionCount);

        // Get answer
        String answer = validator.checkAnswer();
        System.out.println("Your answer: " + answer);

        // Ask if the player wants to play again
        String playAgain = validator.checkPlayAgain();
        System.out.println("Play again: " + playAgain);
    }

    public static void getSelectedQuizzes(){
        SelectedQuizzes selectedQuizzes = new SelectedQuizzes();

        // Get 3 random Programming questions
        List<Quizzes.Question> questions = selectedQuizzes.getSelectedQuizzes("Programming", 3);
        
        // Print the questions
        System.out.println("=== PROGRAMMING QUESTIONS ===");
        for (Quizzes.Question q : questions) {
            System.out.println("\n" + q.getQuestionText());
            System.out.println("Answer: " + q.getCorrectAnswer());
        }

        // Get 5 random questions from all categories
        List<Quizzes.Question> allQuestions = selectedQuizzes.getSelectedQuizzes("All", 5);
        
        System.out.println("\n=== ALL QUESTIONS ===");
        for (Quizzes.Question q : allQuestions) {
            System.out.println("\n" + q.getQuestionText());
            System.out.println("Answer: " + q.getCorrectAnswer());
        }

        // Check available questions
        int available = selectedQuizzes.getAvailableQuestionsCount("All");
        System.out.println("\nAvailable Animal questions: " + available);
    }


}