package librarymanagement.model;

public enum BookCategory {

    FICTION("Fiction"),
    NON_FICTION("Non-fiction"),
    TEXTBOOK("Textbook");

    private String label;

    BookCategory(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
