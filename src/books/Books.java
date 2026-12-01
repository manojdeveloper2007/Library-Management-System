package books;

public class Books {
    private int bookID;
    private String bookName;
    private String author;
    private String category;
    private boolean status;
    public static int total;

    public Books(int bookID, String category, String author, String bookName) {
        this.bookID = bookID;
        this.category = category;
        this.author = author;
        this.bookName = bookName;
        this.status = true;
        Books.total += 1;
    }

    public int getBookID() {
        return bookID;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setBookID(int bookID) {
        this.bookID = bookID;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

}
