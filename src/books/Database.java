package books;
import books.Books;

import java.util.ArrayList;

public class Database {
    private static ArrayList<Books> books = new ArrayList<>();
    public ArrayList<Books> getArr() {
        return books;
    }

    public static boolean checkDuplicate(int bookID) {
        for (Books bk : books) {
            if (bk.getBookID() == bookID) {
                return true;
            }
        }
        return false;
    }

    public static boolean addBook(Books book) {
        for (Books bk : books) {
            if (bk.getBookID() == book.getBookID()) {
                return false;
            }
        }
        books.add(book);
        return true;
    }

    public static boolean removeBook(int bookID) {
        for (Books book : books) {
            if (book.getBookID() == bookID) {
                books.remove(book);
                return true;
            }
        }
        return false;
    }

    public static ArrayList<Books> getAllBooks() {
        return books;
    }
}
