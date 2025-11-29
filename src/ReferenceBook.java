public class ReferenceBook extends LibraryBook implements Book {
    private int addition;
    private boolean isPrem;

    public ReferenceBook(String isbn, String title, int daysOverdue, int addition, boolean isPrem) {
        super(isbn, title, daysOverdue);
        this.addition = addition;
        this.isPrem = isPrem;
    }

    @Override
    public double calculateLateFee() {
        double baseFee = getDaysOverdue() * 0.75;
        if (isPrem = true){
           return baseFee - 1.5;
        } else {
            return baseFee;
        }
    }

    @Override
    public String toString() {
        return String.format("Reference, %s, %s, %d, %d, %b", getIsbn(), getTitle(), addition, getDaysOverdue(), isPrem);
    }

    public int getAddition() {
        return addition;
    }

    public void setAddition(int addition) {
        this.addition = addition;
    }

    public boolean isPrem() {
        return isPrem;
    }

    public void setPrem(boolean prem) {
        isPrem = prem;
    }
}