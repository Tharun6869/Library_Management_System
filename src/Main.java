import exception.BookNotAvailableException;
import exception.DuplicateBookException;
import exception.InvalidReturnException;
import model.Book;
import model.Member;
import model.ReferenceBook;
import serviece.Library;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        // Default Books
        try {

            library.addBook(new Book(101,
                    "Java Programming",
                    "James Gosling"));

            library.addBook(new Book(102,
                    "Spring Boot",
                    "Rod Johnson"));

            library.addBook(new Book(103,
                    "Data Structures",
                    "Mark Allen"));

            library.addBook(new ReferenceBook(
                    201,
                    "Java Complete Reference",
                    "Herbert Schildt",
                    "Reference"));

        } catch (DuplicateBookException e) {

            System.out.println(e.getMessage());

        }

        // Default Members

        library.addMember(
                new Member(
                        1,
                        "Tharun",
                        "tharun@gmail.com",
                        "9876543210"));

        library.addMember(
                new Member(
                        2,
                        "Rahul",
                        "rahul@gmail.com",
                        "9876543211"));

        while (true) {
            System.out.println("======================================");
            System.out.println("      LIBRARY MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Register Member");
            System.out.println("2. Add Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Available Books");
            System.out.println("6. Display Issued Books");
            System.out.println("7. Display Members");
            System.out.println("8. Search Book by ID");
            System.out.println("9. Search Book by Title");
            System.out.println("10. Library Report");
            System.out.println("11. Exit");
            System.out.print("\nEnter Choice : ");

            try {

                int choice = sc.nextInt();

                switch (choice) {

                    // Register Member
                    case 1:

                        System.out.print("Enter Member ID : ");
                        int memberId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Member Name : ");
                        String memberName = sc.nextLine();

                        System.out.print("Enter Email : ");
                        String email = sc.nextLine();

                        System.out.print("Enter Phone Number : ");
                        String phone = sc.nextLine();

                        library.addMember(
                                new Member(
                                        memberId,
                                        memberName,
                                        email,
                                        phone));

                        break;

                    // Add Book
                    case 2:

                        System.out.println("\n1. Normal Book");
                        System.out.println("2. Reference Book");

                        System.out.print("Choose Type : ");
                        int type = sc.nextInt();

                        System.out.print("Book ID : ");
                        int bookId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Title : ");
                        String title = sc.nextLine();

                        System.out.print("Author : ");
                        String author = sc.nextLine();

                        if (type == 1) {

                            library.addBook(
                                    new Book(
                                            bookId,
                                            title,
                                            author));

                        }

                        else if (type == 2) {

                            System.out.print("Category : ");

                            String category = sc.nextLine();

                            library.addBook(
                                    new ReferenceBook(
                                            bookId,
                                            title,
                                            author,
                                            category));

                        }

                        else {

                            System.out.println("Invalid Book Type.");

                        }

                        break;
                    // Issue Book
                    case 3:

                        System.out.print("Enter Member ID : ");
                        memberId = sc.nextInt();

                        System.out.print("Enter Book ID : ");
                        bookId = sc.nextInt();

                        library.issueBook(bookId, memberId);

                        break;

                    // Return Book
                    case 4:

                        System.out.print("Enter Member ID : ");
                        memberId = sc.nextInt();

                        System.out.print("Enter Book ID : ");
                        bookId = sc.nextInt();

                        library.returnBook(bookId, memberId);

                        break;

                    // Display Available Books
                    case 5:

                        library.displayAvailableBooks();

                        break;

                    // Display Issued Books
                    case 6:

                        library.displayIssuedBooks();

                        break;

                    // Display Members
                    case 7:

                        library.displayMembers();

                        break;

                    // Library Report
                    // Search Book by ID
                    case 8:

                        System.out.print("Enter Book ID : ");
                        int searchId = sc.nextInt();

                        library.searchBookById(searchId);

                        break;

// Search Book by Title
                    case 9:

                        sc.nextLine();

                        System.out.print("Enter Book Title : ");
                        String searchTitle = sc.nextLine();

                        library.searchBookByTitle(searchTitle);

                        break;

// Library Report
                    case 10:

                        library.displayStatistics();

                        break;

// Exit
                    case 11:

                        System.out.println("\n====================================");
                        System.out.println("Thank You For Using");
                        System.out.println("Library Management System");
                        System.out.println("====================================");

                        sc.close();
                        System.exit(0);

                        break;

                    default:

                        System.out.println("Invalid Choice!");

                }

            }

            catch (InputMismatchException e) {

                System.out.println("\nInvalid Input!");
                System.out.println("Please enter numbers where required.");

                sc.nextLine();

            }

            catch (DuplicateBookException e) {

                System.out.println("\nError : " + e.getMessage());

            }

            catch (BookNotAvailableException e) {

                System.out.println("\nError : " + e.getMessage());

            }

            catch (InvalidReturnException e) {

                System.out.println("\nError : " + e.getMessage());

            }

            catch (IllegalArgumentException e) {

                System.out.println("\nValidation Error : " + e.getMessage());

            }

            catch (Exception e) {

                System.out.println("\nUnexpected Error : " + e.getMessage());

            }

        }

    }

}