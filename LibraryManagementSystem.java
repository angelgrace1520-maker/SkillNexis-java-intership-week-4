
import java.util.*;
import java.io.*;

class Book {
    int id;
    String name;
    String author;
    boolean issued;

    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
        issued = false;
    }
}

public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<Book>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadBooks();

        int choice;

        do {
            System.out.println("\n1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    saveBooks();
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }

    static void addBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Book b : books) {
            if (b.id == id) {
                System.out.println("Book ID already exists");
                return;
            }
        }

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, name, author));

        saveBooks();

        System.out.println("Book Added Successfully");
    }

    static void viewBooks() {

        for (Book b : books) {
            System.out.println(b.id + " " + b.name + " " +
                    b.author + " " +
                    (b.issued ? "Issued" : "Available"));
        }
    }

    static void searchBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                System.out.println(b.name + " - " + b.author);
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    static void issueBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                if (!b.issued) {
                    b.issued = true;
                    saveBooks();
                    System.out.println("Book Issued");
                } else {
                    System.out.println("Already Issued");
                }
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    static void returnBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                if (b.issued) {
                    b.issued = false;
                    saveBooks();
                    System.out.println("Book Returned");
                } else {
                    System.out.println("Book is already available");
                }
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    static void saveBooks() {

        try {
            PrintWriter pw = new PrintWriter("books.txt");

            for (Book b : books) {
                pw.println(b.id + "|" + b.name + "|" +
                        b.author + "|" + b.issued);
            }

            pw.close();

        } catch (Exception e) {
            System.out.println("File Error");
        }
    }

    static void loadBooks() {

        try {
            File file = new File("books.txt");

            if (!file.exists()) {
                return;
            }

            Scanner fs = new Scanner(file);

            while (fs.hasNextLine()) {
                String[] data = fs.nextLine().split("\\|", 4);

                if (data.length == 4) {
                    Book b = new Book(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2]
                    );

                    b.issued = Boolean.parseBoolean(data[3]);
                    books.add(b);
                }
            }

            fs.close();

        } catch (Exception e) {
            System.out.println("File Error");
        }
    }
}
