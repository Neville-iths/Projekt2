
public class Main {

    public static void main(String arg[]){
        System.out.println("Hello wrold");
        checkInputValidator();
     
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
}