import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice = 0;

        do {
            System.out.println("\n==================================");
            System.out.println("    LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.println("==================================");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Book ID. Enter a number.");
                        sc.nextLine();
                        break;
                    }

                    int id = sc.nextInt();
                    sc.nextLine();

                    if (id <= 0) {
                        System.out.println("Book ID must be positive.");
                        break;
                    }

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine().trim();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine().trim();

                    if (name.isEmpty() || author.isEmpty()) {
                        System.out.println("Book name and author cannot be empty.");
                        break;
                    }

                    Book book = new Book(id, name, author);
                    library.addBook(book);
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID to search: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Book ID. Enter a number.");
                        sc.nextLine();
                        break;
                    }

                    id = sc.nextInt();
                    sc.nextLine();

                    library.searchBook(id);
                    break;

                case 4:
                    System.out.print("Enter Book ID to issue: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Book ID. Enter a number.");
                        sc.nextLine();
                        break;
                    }

                    id = sc.nextInt();
                    sc.nextLine();

                    library.issueBook(id);
                    break;

                case 5:
                    System.out.print("Enter Book ID to return: ");

                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid Book ID. Enter a number.");
                        sc.nextLine();
                        break;
                    }

                    id = sc.nextInt();
                    sc.nextLine();

                    library.returnBook(id);
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using the Library Management System!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1 to 6.");
            }

        } while (choice != 6);

        sc.close();
    }
}