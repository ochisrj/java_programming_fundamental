package term2.homework.OOP_Lab3.BookShell;

public class Book {
    private String bookID;
    private String title;
    private String author;
    private char status;

    public Book(String bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.status = 'A'; // ค่าเริ่มต้น: ว่างให้ยืม
    }

    public String getBookID() {
        return this.bookID;
    }

    public char getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public void updateStatus() {
        if (this.status == 'A') {
            this.status = 'U';
        } else {
            this.status = 'A';
        }
    }

    public String checkStatus() {
        if (this.status == 'A') {
            return "Available";
        } else {
            return "Unavailable";
        }
    }

    @Override
    public String toString() {
        return "Book ID: " + this.bookID +
                ", Title: " + this.title +
                ", Author: " + this.author +
                ", Status: " + this.checkStatus();
    }
}