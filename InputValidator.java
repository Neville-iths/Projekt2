
import java.util.Scanner;

public class InputValidator {

    private Scanner scanner = new Scanner(System.in);

    // Gets a valid player name.
    public String checkPlayerName() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        while (name.trim().isEmpty() || !name.matches("[a-zA-Z ]+")) {
            System.out.println("Invalid name! Use letters only.");
            System.out.print("Enter your name again: ");
            name = scanner.nextLine();
        }

        return name;
    }

    // Gets a valid category choice.
    public int checkCategory(String[] categories) {

        int choice = -1;

        while (choice < 0 || choice >= categories.length) {

            System.out.print("Choose a category: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Please enter a number.");
                scanner.nextLine();
            }

            if (choice < 0 || choice >= categories.length) {
                System.out.println("Invalid category. Try again.");
            }
        }

        return choice;
    }

    // Gets a valid number of questions.
    public int checkQuestionCount(int maxQuestions) {
        System.out.print("How many questions do you want? ");
        int number = scanner.nextInt();

        while (number < 1 || number > maxQuestions) {
            System.out.println("Invalid number. Please enter between 1 and " + maxQuestions );
            number = scanner.nextInt();
        }

        return number;
    }

    // Gets a valid answer.
    public String checkAnswer() {
        scanner.nextLine();
        System.out.print("Choose A, B, C or D: ");
        String answer = scanner.nextLine();

        while (!answer.trim().toUpperCase().matches("[ABCD]")) {
            System.out.println("Invalid answer. Choose A, B, C or D.");
            answer = scanner.nextLine();
        }

        return answer.toUpperCase();
    }

    // Gets a valid Yes or No choice.
    public String checkPlayAgain() {
        System.out.print("Do you want to play again? (yes/no): ");
        String choice = scanner.nextLine();

        while (!choice.equalsIgnoreCase("yes") &&
               !choice.equalsIgnoreCase("no")) {
            System.out.println("Please enter Yes or No.");
            choice = scanner.nextLine();
        }

        return choice;
    }
}
