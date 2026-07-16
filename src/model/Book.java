package model;

import java.time.LocalDate;

public class Book {

    private int id;
    private String title;
    private String author;
    private boolean issued;

    // NEW FEATURES
    private int issuedToMemberId;      // Stores who borrowed the book
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;

    public Book(int id, String title, String author) {

        this.id = id;
        this.title = title;
        this.author = author;

        this.issued = false;

        this.issuedToMemberId = 0;

        this.issueDate = null;
        this.dueDate = null;
        this.returnDate = null;

        this.fine = 0;
    }

    // --------------------
    // GETTERS & SETTERS
    // --------------------

    public int getId() {
        return id;
    }

    public void setId(int id) {

        if(id <= 0){
            throw new IllegalArgumentException("Invalid Book ID");
        }

        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {

        if(title == null || title.trim().isEmpty()){

            throw new IllegalArgumentException("Book title cannot be empty.");

        }

        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {

        if(author == null || author.trim().isEmpty()){

            throw new IllegalArgumentException("Author name cannot be empty.");

        }

        this.author = author;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public int getIssuedToMemberId() {
        return issuedToMemberId;
    }

    public void setIssuedToMemberId(int issuedToMemberId) {
        this.issuedToMemberId = issuedToMemberId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public double getFine() {
        return fine;
    }

    public void setFine(double fine) {
        this.fine = fine;
    }

    @Override
    public String toString() {

        return "Book ID           : " + id +
                "\nTitle             : " + title +
                "\nAuthor            : " + author +
                "\nIssued            : " + issued +
                "\nIssued To Member  : " +
                (issuedToMemberId == 0 ? "None" : issuedToMemberId) +
                "\nIssue Date        : " + issueDate +
                "\nDue Date          : " + dueDate +
                "\nReturn Date       : " + returnDate +
                "\nFine              : ₹" + fine;
    }

}