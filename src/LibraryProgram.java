public class LibraryProgram {
    public static void main(String[] args) {

        LibraryCatalog catalog = new LibraryCatalog();

        ReferenceBook book1 = new ReferenceBook("12345", "The Great Novel", 0, 3, true);
        ReferenceBook book2 = new ReferenceBook("12346", "The Worst Novel", 5, 1, false);
        FictionBook book3 = new FictionBook("12347", "Java For Dummies", 1, "Javatar");

        catalog.addBook(book1);
        catalog.addBook(book2);
        catalog.addBook(book3);

        catalog.addBook(book1);
        catalog.removeBook("54321");
        System.out.println();

        System.out.println("Late fees:");
        catalog.printAllLateFees();
        System.out.println();

        System.out.println("Sorted by late fee:");
        catalog.printSortedByLateFee();
        System.out.println();

        System.out.println("Sorted by title:");
        catalog.printSortedByTitle();
        System.out.println();

        catalog.saveToFile("library.txt");
        System.out.println();

        LibraryCatalog catalog2 = new LibraryCatalog();
        catalog2.loadFromFile("library.txt");

        catalog2.printAllLateFees();
    }
}