import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class LibraryCatalog {
    private HashMap<String, Book> catalog = new HashMap<>();

    public LibraryCatalog() {
        this.catalog = catalog;
    }

    public void addBook(Book b) {
        if (catalog.containsKey(b.getIsbn())) {
            System.out.println("Грешка: Книга с ISBN " + b.getIsbn() + " вече съществува.");
        } else {
            catalog.put(b.getIsbn(), b);
        }
    }

    public void removeBook(String isbn) {
        if (catalog.containsKey(isbn)) {
            catalog.remove(isbn);
        } else {
            System.out.println("Грешка: Книга с ISBN " + isbn + " не е намерена.");
        }
    }

    public Book getBook(String isbn) {
        return catalog.get(isbn);
    }

    public void printAllLateFees() {
        for (Book b : catalog.values()) {
            System.out.println("ISBN: " + b.getIsbn() + ", Title: " + b.getTitle() + ", Late fee: " + b.calculateLateFee());
        }
    }

    public void printSortedByLateFee() {
        List<Book> bookList = new ArrayList<>(catalog.values());
        bookList.sort((b1,b2) -> Double.compare(b2.calculateLateFee(), b1.calculateLateFee()));

        printList(bookList);
    }

    public void printSortedByTitle() {
        List<Book> bookList = new ArrayList<>(catalog.values());
        bookList.sort((b1,b2) -> b1.getTitle().compareTo(b2.getTitle()));

        printList(bookList);
    }

    private void printList(List<Book> list) {
        for (Book b : list) {
            System.out.printf("ISBN: %s,  Title: %s, Late fee: %.2f%n ",
                    b.getIsbn(), b.getTitle(), b.calculateLateFee());
        }
    }

    public void saveToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Book b : catalog.values()) {
                writer.write(b.toString());
                writer.newLine();
            }
            System.out.println("Данните са запазени успешно в " + filename);

        } catch (IOException e) {
            System.out.println("Грешка при запис: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try(BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(", ");

                String type = parts[0];
                String isbn = parts[1];
                String title = parts[2];

                Book book = null;

                if(type.equals("Fiction")) {
                    String author = parts[3];
                    int days = Integer.parseInt(parts[4]);

                    book = new FictionBook(isbn, title, days, author);
                    addBook(book);

                } else if(type.equals("Reference")) {
                    int addition = Integer.parseInt(parts[3]);
                    int days = Integer.parseInt(parts[4]);
                    boolean isPremium = Boolean.parseBoolean(parts[5]);

                    book = new ReferenceBook(isbn, title, days, addition, isPremium);
                    addBook(book);
                } else {
                    System.out.println("Непознат тип книга: " + type);
                }
                if (book != null) {
                    addBook(book);
                }
            }

        } catch (IOException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.err.println("Грешка при четене от файл: " + e.getMessage());
        }
    }
}