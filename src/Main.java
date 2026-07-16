import exception.BookNotAvailableException;
import exception.DuplicateBookException;
import exception.InvalidReturnException;
import model.Book;
import model.ReferenceBook;
import serviece.Library;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        try {
            library.addBook(new Book(101, "Java Programming", "James Gosling"));
            library.addBook(new Book(102, "Spring Boot", "Rod Johnson"));
            library.addBook(new ReferenceBook(103, "Data Structures", "Mark Allen", "Reference"));
        } catch (DuplicateBookException e) {
            System.out.println(e.getMessage());
        }

        while (true) {

            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Available Books");
            System.out.println("5. Exit");
            System.out.print("Enter Choice : ");

            try {

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Book ID : ");
                        int id = sc.nextInt();

                        if (id <= 0) {
                            throw new IllegalArgumentException("Book ID must be greater than 0.");
                        }

                        sc.nextLine();

                        System.out.print("Enter Title : ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author : ");
                        String author = sc.nextLine();

                        library.addBook(new Book(id, title, author));

                        break;

                    case 2:

                        System.out.print("Enter Book ID : ");
                        id = sc.nextInt();

                        library.issueBook(id);

                        break;

                    case 3:

                        System.out.print("Enter Book ID : ");
                        id = sc.nextInt();

                        library.returnBook(id);

                        break;

                    case 4:

                        library.displayAvailableBooks();

                        break;

                    case 5:

                        System.out.println("Thank You!");
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice.");

                }

            }

            catch (InputMismatchException e) {

                System.out.println("Invalid Input! Numbers only.");

                sc.nextLine();

            }

            catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());

            }

            catch (DuplicateBookException e) {

                System.out.println(e.getMessage());

            }

            catch (BookNotAvailableException e) {

                System.out.println(e.getMessage());

            }

            catch (InvalidReturnException e) {

                System.out.println(e.getMessage());

            }

            catch (Exception e) {

                System.out.println("Unexpected Error : " + e.getMessage());

            }

        }

    }

}