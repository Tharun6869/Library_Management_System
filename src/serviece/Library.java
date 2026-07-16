package serviece;

import exception.BookNotAvailableException;
import exception.DuplicateBookException;
import exception.InvalidReturnException;
import model.Book;
import model.Member;
import model.ReferenceBook;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books;
    private List<Member> members;
    private double totalFineCollected;

    public Library() {

        books = new ArrayList<>();
        members = new ArrayList<>();
        totalFineCollected = 0;

    }

    public void addBook(Book book) throws DuplicateBookException {

        for (Book b : books) {

            if (b.getId() == book.getId()) {

                throw new DuplicateBookException(
                        "Book ID already exists.");

            }

        }

        books.add(book);

        System.out.println("\nBook Added Successfully.");

    }

    public void addMember(Member member) {

        for (Member m : members) {

            if (m.getMemberId() == member.getMemberId()) {

                System.out.println("Member ID already exists.");

                return;

            }

        }

        members.add(member);

        System.out.println("\nMember Registered Successfully.");

    }

    private Book findBook(int id) {

        for (Book book : books) {

            if (book.getId() == id) {

                return book;

            }

        }

        return null;

    }

    private Member findMember(int memberId) {

        for (Member member : members) {

            if (member.getMemberId() == memberId) {

                return member;

            }

        }

        return null;

    }

    public void issueBook(int bookId, int memberId)
            throws BookNotAvailableException {

        Book book = findBook(bookId);

        if (book == null) {
            throw new BookNotAvailableException("Book not found.");
        }

        Member member = findMember(memberId);

        if (member == null) {
            throw new BookNotAvailableException("Member not found.");
        }

        if (book instanceof ReferenceBook) {
            throw new BookNotAvailableException(
                    "Reference books cannot be issued.");
        }

        if (book.isIssued()) {
            throw new BookNotAvailableException(
                    "Book is already issued.");
        }

        // Issue the book
        book.setIssued(true);

        // Today's date
        book.setIssueDate(java.time.LocalDate.now());

        // Due date = Issue Date + 15 days
        book.setDueDate(book.getIssueDate().plusDays(15));

        book.setReturnDate(null);
        book.setFine(0);

        // Update member record
        member.issueBook();

        // Store who borrowed the book
        book.setIssuedToMemberId(memberId);

        System.out.println("\n==============================");
        System.out.println("Book Issued Successfully");
        System.out.println("==============================");
        System.out.println("Member Name : " + member.getMemberName());
        System.out.println("Book Title  : " + book.getTitle());
        System.out.println("Issue Date  : " + book.getIssueDate());
        System.out.println("Due Date    : " + book.getDueDate());
    }

    public void displayIssuedBooks() {

        boolean found = false;

        System.out.println("\n========== ISSUED BOOKS ==========");

        for (Book book : books) {

            if (book.isIssued()) {

                System.out.println("--------------------------------------");
                System.out.println("Book ID      : " + book.getId());
                System.out.println("Title        : " + book.getTitle());
                System.out.println("Author       : " + book.getAuthor());
                System.out.println("Issued To    : Member " + book.getIssuedToMemberId());
                System.out.println("Issue Date   : " + book.getIssueDate());
                System.out.println("Due Date     : " + book.getDueDate());

                long days = java.time.temporal.ChronoUnit.DAYS.between(
                        java.time.LocalDate.now(),
                        book.getDueDate());

                if (days >= 0) {

                    System.out.println("Days Left    : " + days + " day(s)");

                } else {

                    System.out.println("OVERDUE BY   : " + Math.abs(days) + " day(s)");

                }

                found = true;
            }

        }

        if (!found) {

            System.out.println("No books are currently issued.");

        }

    }

    public void returnBook(int bookId, int memberId)
            throws InvalidReturnException {

        Book book = findBook(bookId);

        if (book == null) {
            throw new InvalidReturnException("Book not found.");
        }

        Member member = findMember(memberId);

        if (member == null) {
            throw new InvalidReturnException("Member not found.");
        }

        if (!book.isIssued()) {
            throw new InvalidReturnException("Book was not issued.");
        }

        if (book.getIssuedToMemberId() != memberId) {

            throw new InvalidReturnException(
                    "This book was not issued to this member.");

        }

        // Return Date
        book.setReturnDate(java.time.LocalDate.now());

        // Fine Calculation
        long extraDays = java.time.temporal.ChronoUnit.DAYS.between(
                book.getDueDate(),
                book.getReturnDate());

        double fine = 0;

        if (extraDays > 0) {

            fine = extraDays * 5;

            book.setFine(fine);

            totalFineCollected += fine;

        }

        book.setIssued(false);

        member.returnBook();
        // Reset member id
        book.setIssuedToMemberId(0);

        System.out.println("\n==============================");
        System.out.println("Book Returned Successfully");
        System.out.println("==============================");
        System.out.println("Book Title   : " + book.getTitle());
        System.out.println("Return Date  : " + book.getReturnDate());

        if (fine > 0) {

            System.out.println("Late By      : " + extraDays + " day(s)");
            System.out.println("Fine         : ₹" + fine);

        } else {

            System.out.println("Returned Within Due Date");
            System.out.println("Fine         : ₹0");

        }

    }

    public void displayAvailableBooks() {

        boolean found = false;

        System.out.println("\n========== AVAILABLE BOOKS ==========");

        for (Book book : books) {

            if (!book.isIssued()) {

                System.out.println("--------------------------------------");
                System.out.println("Book ID : " + book.getId());
                System.out.println("Title   : " + book.getTitle());
                System.out.println("Author  : " + book.getAuthor());

                if (book instanceof ReferenceBook) {

                    System.out.println("Type    : Reference Book");

                } else {

                    System.out.println("Type    : Normal Book");

                }

                found = true;

            }

        }

        if (!found) {

            System.out.println("No books available.");

        }

    }


    public void displayMembers() {

        if (members.isEmpty()) {

            System.out.println("\nNo Members Registered.");

            return;

        }

        System.out.println("\n========= MEMBERS =========");

        for (Member member : members) {

            System.out.println(member);
            System.out.println("-----------------------------");

        }

    }
    public void searchBookById(int id) {

        Book book = findBook(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        System.out.println(book);
    }
    public void searchBookByTitle(String title) {

        boolean found = false;

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {

                System.out.println(book);
                found = true;

            }

        }

        if (!found) {

            System.out.println("Book not found.");

        }

    }

    public void displayStatistics() {

        int issuedBooks = 0;

        for (Book book : books) {

            if (book.isIssued()) {

                issuedBooks++;

            }

        }

        System.out.println("\n======================================");
        System.out.println("         LIBRARY REPORT");
        System.out.println("======================================");

        System.out.println("Total Books        : " + books.size());
        System.out.println("Available Books    : " + (books.size() - issuedBooks));
        System.out.println("Issued Books       : " + issuedBooks);
        System.out.println("Registered Members : " + members.size());
        System.out.println("Fine Collected     : ₹" + totalFineCollected);

    }

}
