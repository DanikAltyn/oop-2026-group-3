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

    public LibraryBook(){
        bookId=idGenerator++;
        title="unknown";
        availableCopies=0;
        totalCopies=5;
    }
    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setTitle(String title) {
        if(title!=null && !title.trim().isEmpty()) {
            this.title = title;
        }
    }

    public void setTotalCopies(int value) {
        if (value < 0 && value >= totalCopies - availableCopies) {
            int borrowed = totalCopies - availableCopies;
            totalCopies = value;
            availableCopies = value - borrowed;
        }
    }

    public LibraryBook(String name, int availableCopies, int totalCopies){
        this();
        setTitle(title);
        setTotalCopies(totalCopies);
        this.availableCopies=0;
        if (availableCopies>=0 && availableCopies <= this.totalCopies){
            this.availableCopies=availableCopies;
        }
    }


}
