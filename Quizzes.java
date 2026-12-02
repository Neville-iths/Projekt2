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

    //  Adds questions to the allQuestions list for each category
    private void loadQuestions() {
        // Category 1: Programming (5 questions)
        allQuestions.add(new Question(
            "Programming",
            "Which keyword is used in Java to create a new object?",
            List.of("new", "create", "make", "object"),
            "new"
        ));
        allQuestions.add(new Question(
            "Programming",
            "Which data type is used in Java to store true or false values?",
            List.of("boolean", "int", "String", "char"),
            "boolean"
        ));
        allQuestions.add(new Question(
            "Programming",
            "What does the acronym JVM stand for?",
            List.of("Java Virtual Machine", "Java Variable Method", "Just Visual Memory", "Java Verified Mode"),
            "Java Virtual Machine"
        ));
        allQuestions.add(new Question(
            "Programming",
            "Which symbol is used to write a single-line comment in Java?",
            List.of("//", "/*", "#", "--"),
            "//"
        ));
        allQuestions.add(new Question(
            "Programming",
            "What is the index position of the first element in a Java array?",
            List.of("0", "1", "-1", "2"),
            "0"
        ));

        // Category 2: Animals (5 questions)
        allQuestions.add(new Question(
            "Animals",
            "What is the fastest land animal in the world?",
            List.of("Cheetah", "Lion", "Antelope", "Ostrich"),
            "Cheetah"
        ));
        allQuestions.add(new Question(
            "Animals",
            "How many hearts does an octopus have?",
            List.of("3", "1", "2", "4"),
            "3"
        ));
        allQuestions.add(new Question(
            "Animals",
            "Which mammal is capable of true flight?",
            List.of("Bat", "Flying squirrel", "Ostrich", "Penguin"),
            "Bat"
        ));
        allQuestions.add(new Question(
            "Animals",
            "What color is a polar bear's skin beneath its white fur?",
            List.of("Black", "Pink", "White", "Gray"),
            "Black"
        ));
        allQuestions.add(new Question(
            "Animals",
            "What is the largest living animal in the world?",
            List.of("Blue whale", "African elephant", "Whale shark", "Sperm whale"),
            "Blue whale"
        ));

        // Category 3: Tricky questions (5 questions)
        allQuestions.add(new Question(
            "Tricky questions",
            "What gets wetter the more it dries?",
            List.of("A towel", "A sponge", "A raincoat", "An umbrella"),
            "A towel"
        ));
        allQuestions.add(new Question(
            "Tricky questions",
            "How many months of the year have 28 days?",
            List.of("All 12", "Only 1", "6 months", "None"),
            "All 12"
        ));
        allQuestions.add(new Question(
            "Tricky questions",
            "Which weighs more: a kilogram of lead or a kilogram of feathers?",
            List.of("They weigh the same", "A kilogram of lead", "A kilogram of feathers", "It depends on air pressure"),
            "They weigh the same"
        ));
        allQuestions.add(new Question(
            "Tricky questions",
            "If you overtake the person in second place in a race, what place are you in now?",
            List.of("Second place", "First place", "Third place", "Last place"),
            "Second place"
        ));
        allQuestions.add(new Question(
            "Tricky questions",
            "What has keys that open no locks?",
            List.of("A piano", "A locksmith", "A treasure chest", "A car"),
            "A piano"
        ));
    }

    // Filters questions by category and shuffles their order
    public List<Question> getQuestionsByCategory(String category) {
        List<Question> selected = new ArrayList<>();
        
        if (category.equals("All")) {
            selected.addAll(allQuestions);
        } else {
            for (Question q : allQuestions) {
                if (q.getCategory().equals(category)) {
                    selected.add(q);
                }
            }
        }
        
        Collections.shuffle(selected);
        return selected;
    }
}