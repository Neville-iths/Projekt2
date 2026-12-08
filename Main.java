import java.util.List;
public class Main {

    public static void main(String arg[]){
        // InputValidator: Reading the players input 
        InputValidator validator = new InputValidator();
        // SelectedQuizzes: Selects the questions
        SelectedQuizzes quiz = new SelectedQuizzes();
        //HighScore: adds highscore to game  
        HighScore highScore = new HighScore();
        // reads old highscore
        highScore.readResults();
        runGame(validator, quiz, highScore);
        
        // Fixing 1: Added play again feature - boolean flag to control game loop
        

    }

    private static void runGame(InputValidator validator,
                            SelectedQuizzes quiz,
                            HighScore highScore) {
        boolean playAgain = true;

        // Fixing 2: Wrapped entire quiz in while loop so players can replay without restarting program
        while (playAgain) {
            System.out.println("\n=== Welcome to ITHS Quiz game ===");
            String name = validator.checkPlayerName().trim();
            Player player = new Player(name);

            // Menu in numbers matches the category position in the array
            String[] categories = {"Programming", "Animals", "Tricky questions", "All"};
            
            // Fixing 3: Removed duplicate category display - checkCategory() already shows the menu
            // This prevents categories from being printed twice
            int choice = validator.checkCategory(categories);
            String category = categories[choice];

            // Rounds based on most questions (10 for all), less if the category has less available
            int available = quiz.getAvailableQuestionsCount(category);
            int maxQuestions = Math.min(10, available);
            System.out.println("You can play 1 to " + maxQuestions + " questions!");
            
            int count = validator.checkQuestionCount(maxQuestions);
            List<Quizzes.Question> questions = quiz.getSelectedQuizzes(category, count);

            // For list position starting at 0, then display i + 1 as question number
            for(int i = 0; i< questions.size(); i++){
                System.out.println(("Question " + (i + 1) + " of " + questions.size()));
                // askQuestion returns true if correct answer, earns 1 point
                if(askQuestion(questions.get(i), validator)){
                    player.increaseScore();
                }
            }
            
            highScore.addResult(player); //add player results to highscore 
            highScore.saveResults(player); //save results to file 
            // Results in the end of quiz
            System.out.println("\n=== Results ===");
            System.out.println("Name: " + player.getName());
            System.out.println("Correct Answers: " + player.getPoints() + " of " + questions.size());
            System.out.println("Total points: " + player.getPoints());
            
            // Fixing 4: Ask if player wants to play again
            // If "yes" - loop continues and starts new game
            // If "no" - loop ends and program exits
            String choice2 = validator.checkPlayAgain();
            if (choice2.equalsIgnoreCase("no")) {
                playAgain = false;
                //Show highscore
                highScore.sortResults();
                highScore.showResults();

                System.out.println("\n>>>Thank you for playing! Goodbye!<<<");
            }
        }

    }
    
    private static boolean askQuestion(Quizzes.Question question, InputValidator validator){
        System.out.println(question.getQuestionText());

        // Shuffle once so the letters still refer to the displayed options when we check the answer
        List<String> options = question.getShuffledOptions();
        String letters = "ABCD";

        for(int i = 0; i < options.size(); i++){
            System.out.println(letters.charAt(i) + ". " + options.get(i));
        }
        // Example: "C" option gives index 2, we check the third option shown
        String answer = validator.checkAnswer().trim();
        int index = letters.indexOf(answer);
        String selectedOption = options.get(index);

        // Compare selected answer with the correct answer stored in question
        if(selectedOption.equals(question.getCorrectAnswer())){
            System.out.println("Correct answer!");
            return true;
        }
        System.out.println("Wrong, The answer was: " + question.getCorrectAnswer());
        return false;
    }
}