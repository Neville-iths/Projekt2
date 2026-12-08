
import java.util.Scanner;

public class InputValidator {

    private Scanner scanner = new Scanner(System.in);

    // Gets a valid player name.
    public String checkPlayerName() {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // Keep asking until name is valid (not empty and only letters/spaces)
        while (name.trim().isEmpty() || !name.matches("[a-zA-Z ]+")) {
            System.out.println("Invalid name! Use letters only.");
            System.out.print("Enter your name again: ");
            name = scanner.nextLine();
        }

        return name;
    }

    // Gets a valid category choice using enum
    // Returns Category enum instead of int
    public Category checkCategory() {
        int choice = -1;
        
        // Category.values() gives us all enum values as an array
        Category[] categories = Category.values();

        while (choice < 0 || choice >= categories.length) {
            // Fixing 5: Display all categories with numbers so user knows their options
            System.out.println("Choose a category:");
            for (int i = 0; i < categories.length; i++) {
                // Use getDisplayName() to show the category name
                System.out.println("  " + i + " - " + categories[i].getDisplayName());
            }
            System.out.print("Enter your choice: ");

            // Check if input is an integer before reading
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume leftover newline
            } else {
                System.out.println("Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            }

            // Validate that choice is within valid range
            if (choice < 0 || choice >= categories.length) {
                System.out.println("Invalid category. Try again.");
            }
        }

        // Return the selected Category enum
        return categories[choice];
    }

    // Gets a valid number of questions.
    public int checkQuestionCount(int maxQuestions) {
        int number = -1;
        
        while (number < 1 || number > maxQuestions) {
            System.out.print("How many questions do you want? ");
            
            // Fixing 4: Check if input is integer before reading to prevent crash
            if (scanner.hasNextInt()) {
                number = scanner.nextInt();
                // Fixing 3: Consume leftover newline after nextInt() to prevent answer skip
                scanner.nextLine();
                
                // Validate range
                if (number < 1 || number > maxQuestions) {
                    System.out.println("Invalid number. Please enter between 1 and " + maxQuestions);
                }
            } else {
                // Handle invalid input like decimals (0.5) or text (abc)
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine(); // Clear the invalid input from buffer
            }
        }

        return number;
    }

    // Gets a valid answer.
    public String checkAnswer() {
        System.out.print("Choose A, B, C or D: ");
        // Fixing 1 & 2: Removed extra nextLine(), apply trim and uppercase immediately
        String answer = scanner.nextLine().trim().toUpperCase();

        // Keep asking until user enters A, B, C, or D
        while (!answer.matches("[ABCD]")) {
            System.out.println("Invalid answer. Choose A, B, C or D.");
            answer = scanner.nextLine().trim().toUpperCase();
        }

        return answer;
    }

    // Gets a valid Yes or No choice.
    public String checkPlayAgain() {
        System.out.print("Do you want to play again? (yes/no): ");
        String choice = scanner.nextLine();

        // Keep asking until user enters yes or no (case insensitive)
        while (!choice.equalsIgnoreCase("yes") &&
               !choice.equalsIgnoreCase("no")) {
            System.out.println("Please enter Yes or No.");
            choice = scanner.nextLine();
        }

        return choice;
    }
}
