import java.sql.Connection;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Quick connection test so failures show up immediately with a clear message
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("Connected to database successfully!\n");
        } catch (Exception e) {
            System.out.println("Could not connect to the database.");
            System.out.println("Reason: " + e.getMessage());
            System.out.println("Check README.md - Troubleshooting section.");
            return;
        }

        LibraryDAO dao = new LibraryDAO();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Available Books");
            System.out.println("3. View All Books");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    dao.addBook(title, author);
                    break;

                case "2":
                    List<Book> available = dao.getAvailableBooks();
                    printBooks(available);
                    break;

                case "3":
                    List<Book> all = dao.getAllBooks();
                    printBooks(all);
                    break;

                case "4":
                    System.out.print("Enter book ID to issue: ");
                    int issueId = Integer.parseInt(sc.nextLine().trim());
                    dao.issueBook(issueId);
                    break;

                case "5":
                    System.out.print("Enter book ID to return: ");
                    int returnId = Integer.parseInt(sc.nextLine().trim());
                    dao.returnBook(returnId);
                    break;

                case "6":
                    System.out.print("Enter book ID to delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine().trim());
                    dao.deleteBook(deleteId);
                    break;

                case "7":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option, try again.");
            }
            System.out.println();
        }

        sc.close();
    }

    private static void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        System.out.printf("%-4s %-30s %-20s %s%n", "ID", "TITLE", "AUTHOR", "STATUS");
        for (Book b : books) {
            System.out.println(b);
        }
    }
}
