package MyPackage;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LibrarySystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Inventory inventory = new Inventory();

        int choice = 0;

        while (choice != 6) {

            System.out.println();
            System.out.println("===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search by Title");
            System.out.println("5. Print All Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {

                choice = input.nextInt();
                input.nextLine();

                switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Enter Title: ");
                    String title = input.nextLine();

                    System.out.print("Enter Author: ");
                    String author = input.nextLine();

                    System.out.print("Enter ISBN: ");
                    String isbn = input.nextLine();

                    System.out.print("Enter Number of Pages: ");
                    int pages = input.nextInt();
                    input.nextLine();

                    Book book = new Book(id, title, author, isbn, pages);

                    inventory.addBook(book);

                    System.out.println("Book added to the library.");

                    break;

                case 2:

                    System.out.print("Enter Book ID: ");
                    id = input.nextInt();
                    input.nextLine();

                    if (inventory.borrowBook(id)) {

                        System.out.println("Book successfully borrowed.");

                    } else {

                        System.out.println("Book not found or already borrowed.");

                    }

                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    id = input.nextInt();
                    input.nextLine();

                    if (inventory.returnBook(id)) {

                        System.out.println("Book successfully returned.");

                    } else {

                        System.out.println("Book is not currently borrowed.");

                    }

                    break;

                case 4:

                    System.out.print("Enter title to search: ");
                    String search = input.nextLine();

                    inventory.searchByTitle(search);

                    break;

                case 5:

                    inventory.printAll();

                    break;

                case 6:

                    System.out.println("Exiting the program. Goodbye!");

                    break;

                default:

                    System.out.println("Invalid menu option.");

                }

            } catch (InputMismatchException e) {

                System.out.println("Invalid input.");

                input.nextLine();

            }

        }

        input.close();

    }

}