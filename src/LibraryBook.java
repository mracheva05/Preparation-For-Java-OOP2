public class LibraryBook {
    private String isbn;
    private String title;
    private int daysOverdue;

    public LibraryBook(String isbn, String title, int daysOverdue) {
        this.isbn = isbn;
        this.title = title;
        this.daysOverdue = daysOverdue;
    }

    @Override
    public String toString() {
        return "LibraryBook{" +
                "isbn='" + isbn + '\'' +
                ", title='" + title + '\'' +
                ", daysOverdue=" + daysOverdue +
                '}';
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDaysOverdue() {
        return daysOverdue;
    }

    public void setDaysOverdue(int daysOverdue) {
        this.daysOverdue = daysOverdue;
    }
}