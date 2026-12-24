public class Main {
    public static void main(String[] args) {
        LibraryBook[] items = new LibraryBook[3];
        items[0] = new LibraryBook();
        items[0].setTitle("Sample A");
        items[1] = new LibraryBook("Sample B", 6, 10);
        items[2] = new LibraryBook("Sample C", 6, 10);

        for (int i = 0; i < items.length; i++){
            System.out.println(items[i]);
        }

    }
}
