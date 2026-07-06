package MyPackage;

import java.util.ArrayList;

public class Inventory {

    private ArrayList<Book> availableBooks;
    private ArrayList<Book> borrowedBooks;

    public Inventory() {

        availableBooks = new ArrayList<>();
        borrowedBooks = new ArrayList<>();

    }

    public void addBook(Book book) {

        availableBooks.add(book);

    }

    public boolean borrowBook(int id) {

        for (Book book : availableBooks) {

            if (book.getId() == id) {

                borrowedBooks.add(book);
                availableBooks.remove(book);

                return true;

            }

        }

        return false;

    }

    public boolean returnBook(int id) {

        for (Book book : borrowedBooks) {

            if (book.getId() == id) {

                availableBooks.add(book);
                borrowedBooks.remove(book);

                return true;

            }

        }

        return false;

    }

    public void printAll() {

        if (availableBooks.isEmpty()) {

            System.out.println("No books in library.");
            return;

        }

        for (Book book : availableBooks) {

            book.printBookInfo();

        }

    }

    public void searchByTitle(String title) {

        boolean found = false;

        for (Book book : availableBooks) {

            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {

                book.printBookInfo();
                found = true;

            }

        }

        if (!found) {

            System.out.println("No matching book found.");

        }

    }

    public int getMainInventoryCount() {

        return availableBooks.size();

    }

}