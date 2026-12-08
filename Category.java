// Enum for quiz categories - prevents typos and makes code safer
public enum Category {
    // Define all available categories
    PROGRAMMING("Programming"),
    ANIMALS("Animals"),
    TRICKY_QUESTIONS("Tricky questions"),
    ALL("All");
    
    // Store the display name for each category
    private final String displayName;
    
    // Constructor - runs when enum is created
    Category(String displayName) {
        this.displayName = displayName;
    }
    
    // Get the display name (for printing to user)
    public String getDisplayName() {
        return displayName;
    }
}
