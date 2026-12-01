package library;
import books.Books;
import books.Database;

import javax.xml.crypto.Data;
import java.util.ArrayList;
import java.util.Scanner;

public class Operations {
    private static Books book;
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Books> bk = Database.getAllBooks();

    public static void addBooks() {

        System.out.print("Book ID : ");
        int bookID = sc.nextInt();

        sc.nextLine();

        boolean isDuplicate = Database.checkDuplicate(bookID);

        if (isDuplicate) {
            System.out.println("This is Duplicate Book , so please add correct book");
            return;
        }

        System.out.print("Book Name : ");
        String bookName = sc.nextLine();

        System.out.print("Author Name : ");
        String author = sc.nextLine();

        System.out.print("Category of the Book : ");
        String category = sc.nextLine();

        book = new Books(bookID , bookName , author , category);
        boolean isAdd = Database.addBook(book);

        if (isAdd) {
            System.out.println("Book Added Successfully");
        }
        else {
            System.out.println("Already Book Exist");
        }
    }

    public static void removeBook() {
        System.out.print("Enter Book ID : ");
        int bookID = sc.nextInt();

        boolean isRemove = Database.removeBook(bookID);

        if (isRemove) {
            System.out.printf("Book ID %d Deleted Successfully",bookID);
            Books.total -= 1;
        }

        else{
            System.out.println("Book is not exist to delete");
        }
    }

    public static void displayAll() {
        System.out.println("\tBookID \tName\t\tAuthor");
        System.out.println("--------------------------------------------------");
        for (Books book : bk) {
            System.out.println("\t"+book.getBookID()+" \t"+book.getBookName()+"\t\t"+book.getAuthor());
        }
        System.out.println("\nTotal  =  "+Books.total);
    }

    public static void searchBook() {

        System.out.print("Enter Book ID : ");
        int bookID = sc.nextInt();

        for (Books book : bk) {
            if (book.getBookID() == bookID) {
                System.out.println("\tBookID \tName\t\tAuthor");
                System.out.println("--------------------------------------------------");
                System.out.println("\t"+book.getBookID()+" \t"+book.getBookName()+"\t\t"+book.getAuthor());
                break;
            }
        }
        System.out.println("Book does not exist");
    }

    public static void borrowBook() {
        System.out.print("Enter Book ID : ");
        int bookID = sc.nextInt();

        for (Books book : bk) {
            if (book.getBookID() == bookID) {
                if (book.isStatus()) {
                    book.setStatus(false);
                    System.out.println("Book borrowed successfully");
                    break;
                }
            }
        }
        System.out.println("Someone is already borrow this book");
    }

    public static void returnBook() {
        System.out.print("Enter Book ID : ");
        int bookID = sc.nextInt();


        for (Books book : bk) {
            if (book.getBookID() == bookID) {
                if (book.isStatus()) {
                    System.out.println("Book is already in library");
                }
                else {
                    book.setStatus(true);
                    System.out.println("Okay,you return the book in library");
                }
            }
            else {
                System.out.println("Sorry this book is not available in library");
            }
        }
    }

    public static void availableBooks() {
        System.out.println("\tBookID \tName\t\tAuthor");
        System.out.println("--------------------------------------------------");
        for (Books book : bk) {
            if (book.isStatus()) {
                System.out.println("\t"+book.getBookID()+" \t"+book.getBookName()+"\t\t"+book.getAuthor());
            }
        }
    }

    public static void borrowedBooks() {
        System.out.println("\tBookID \tName\t\tAuthor");
        System.out.println("--------------------------------------------------");
        for (Books book : bk) {
            if (!book.isStatus()) {
                System.out.println("\t"+book.getBookID()+" \t"+book.getBookName()+"\t\t"+book.getAuthor());
            }
        }
    }
}

