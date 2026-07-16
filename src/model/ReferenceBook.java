package model;

public class ReferenceBook extends Book {

    private String category;

    public ReferenceBook(int id, String title, String author, String category) {
        super(id, title, author);
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return super.toString() + "\nCategory : " + category;
    }
}