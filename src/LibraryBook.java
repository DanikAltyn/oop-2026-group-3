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
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public int getTotalCopies() {
        return totalCopies;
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
        if (value > 0 && value >= totalCopies - availableCopies) {
            int borrowed = totalCopies - availableCopies;
            totalCopies = value;
            availableCopies = value - borrowed;
        }
    }
    private boolean isValidQuantity(int amount){
        return amount > 0;
    }

    public LibraryBook(String title, int availableCopies, int totalCopies){
        this();
        setTitle(title);
        if (totalCopies > 0) {
            this.totalCopies = totalCopies;
        }
        this.availableCopies=0;
        if (availableCopies>=0 && availableCopies <= this.totalCopies){
            this.availableCopies=availableCopies;
        }
    }


    public boolean returnBooks(int amount) {
        if (!isValidQuantity(amount) || amount > totalCopies - availableCopies) {
            return false;
        }
        availableCopies += amount;
        return true;
    }

    public boolean borrowBooks(int amount){
        if(!isValidQuantity(amount) || amount > availableCopies){
            return false;
        }
        availableCopies -= amount;
        return true;
    }

    @Override
    public String toString(){
        return "ID: " + bookId + ", Name: " + title + ", State:" + availableCopies + ", Limit:" + totalCopies;
    }

}
