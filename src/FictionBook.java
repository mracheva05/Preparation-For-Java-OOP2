public class FictionBook extends LibraryBook implements Book {
    private String author;

    public FictionBook(String isbn, String title, int daysOverdue, String author) {
        super(isbn, title, daysOverdue);
        this.author = author;
    }

    @Override
    public double calculateLateFee() {
        return getDaysOverdue() * 0.5;
    }

    @Override
    public String toString() {
        return String.format("Fiction, %s, %s, %s, %d", getIsbn(), getTitle(), author, getDaysOverdue());
    }
}