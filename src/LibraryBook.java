public class LibraryBook {
    // Validation rules:
    // - title must not be null or blank
    // - totalCopies must be positive
    // - availableCopies must be from 0 to totalCopies
    // - invalid setters and operations must not change the state

    private int bookId;
    private String title;
    private int availableCopies;
    private int totalCopies;
    private static int idGenerator = 1;
}
