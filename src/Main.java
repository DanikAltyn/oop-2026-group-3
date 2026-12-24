import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryBook[] items = new LibraryBook[3];
        items[0] = new LibraryBook();
        items[0].setTitle("Sample A");
        items[0].setTotalCopies(10);
        items[1] = new LibraryBook("Sample B", 6, 10);
        items[2] = new LibraryBook("Sample C", 6, 10);

        displayBooks(items);
        try (Scanner input = new Scanner(System.in)) {
            int choice;
            do {
                System.out.println("\n===== LIBRARY MENU =====");
                System.out.println("1. Display all books");
                System.out.println("2. Return books");
                System.out.println("3. Borrow books");
                System.out.println("4. Check available copies");
                System.out.println("5. Change total copies");
                System.out.println("0. Exit");
                Integer option = readInt(input, "Enter your choice: ");
                if (option == null) return;
                choice = option;
                if (choice == 0) break;
                if (choice == 1) {
                    displayBooks(items);
                    continue;
                }
                if (choice < 2 || choice > 5) {
                    System.out.println("Invalid choice.");
                    continue;
                }

                Integer id = readInt(input, "Enter book ID: ");
                if (id == null) return;
                LibraryBook book = findBook(items, id);
                if (book == null) {
                    System.out.println("Book not found.");
                    continue;
                }

                switch (choice) {
                    case 2:
                    case 3:
                        Integer amount = readInt(input, "Enter amount: ");
                        if (amount == null) return;
                        boolean success = choice == 2
                                ? book.returnBooks(amount) : book.borrowBooks(amount);
                        System.out.println(success ? "Accepted." : "Rejected.");
                        System.out.println("Available copies: " + book.getAvailableCopies());
                        break;
                    case 4:
                        System.out.println("Available copies: " + book.getAvailableCopies());
                        break;
                    case 5:
                        Integer total = readInt(input, "Enter new total: ");
                        if (total == null) return;
                        book.setTotalCopies(total);
                        System.out.println(book.getTotalCopies() == total ? "Accepted." : "Rejected.");
                        System.out.println("Total copies: " + book.getTotalCopies());
                        break;
                }
            } while (choice != 0);
        }
    }

    private static void displayBooks(LibraryBook[] items) {
        for (LibraryBook book : items) {
            System.out.println(book);
        }
    }

    private static LibraryBook findBook(LibraryBook[] items, int id) {
        for (LibraryBook book : items) {
            if (book.getBookId() == id) return book;
        }
        return null;
    }

    private static Integer readInt(Scanner input, String prompt) {
        System.out.print(prompt);
        while (!input.hasNextInt()) {
            if (!input.hasNext()) return null;
            input.next();
            System.out.print("Please enter an integer: ");
        }
        return input.nextInt();
    }
}
