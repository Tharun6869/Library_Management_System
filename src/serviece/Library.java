package serviece;

import exception.BookNotAvailableException;
import exception.DuplicateBookException;
import exception.InvalidReturnException;
import model.Book;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) throws DuplicateBookException {

        for (Book b : books) {

            if (b.getId() == book.getId()) {
                throw new DuplicateBookException("Book ID already exists.");
            }

        }

        books.add(book);

        System.out.println("Book Added Successfully.");
    }

    public void issueBook(int id) throws BookNotAvailableException {

        for (Book book : books) {

            if (book.getId() == id) {

                if (book.isIssued()) {
                    throw new BookNotAvailableException("Book is already issued.");
                }

                book.setIssued(true);

                System.out.println("Book Issued Successfully.");

                return;
            }

        }

        throw new BookNotAvailableException("Book not found.");
    }

    public void returnBook(int id) throws InvalidReturnException {

        for (Book book : books) {

            if (book.getId() == id) {

                if (!book.isIssued()) {
                    throw new InvalidReturnException("Book was not issued.");
                }

                book.setIssued(false);

                System.out.println("Book Returned Successfully.");

                return;
            }

        }

        throw new InvalidReturnException("Book not found.");
    }

    public void displayAvailableBooks() {

        boolean found = false;

        System.out.println("\nAvailable Books");

        for (Book book : books) {

            if (!book.isIssued()) {

                System.out.println("--------------------------");
                System.out.println(book);

                found = true;
            }

        }

        if (!found) {
            System.out.println("No Books Available.");
        }

    }

}