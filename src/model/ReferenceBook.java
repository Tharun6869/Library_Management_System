package model;

public class ReferenceBook extends Book {

    private String category;
    private boolean canBeIssued;

    public ReferenceBook(int id, String title, String author, String category) {
        super(id, title, author);
        this.category = category;
        this.canBeIssued = false;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {

        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty.");
        }

        this.category = category;
    }

    public boolean isCanBeIssued() {
        return canBeIssued;
    }

    @Override
    public String toString() {

        return super.toString() +
                "\nCategory     : " + category +
                "\nIssue Allowed: " + (canBeIssued ? "Yes" : "No");
    }

}