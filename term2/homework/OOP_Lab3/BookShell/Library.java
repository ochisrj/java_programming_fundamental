package term2.homework.OOP_Lab3.BookShell;

import java.util.Scanner;

public class Library {
    private Book[] book;

    Library(){

    }
    public Library(Book[] book) {
        this.book = book;
    }

    public int searchBook() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter [id/title] of book : ");
        String wantB = sc.nextLine();

        for (int i = 0; i < book.length; i++) {
            String id = book[i].getBookID();
            String title = book[i].getTitle();

            if (id.equals(wantB) || title.equals(wantB)) {
                return i; // เจอแล้ว ส่งตำแหน่ง index กลับไป
            }
        }
        return -1; // วนจนจบแล้วยังไม่เจอ
    }

    public void borrowBook(String wantB) {
        boolean found = false;

        for (int i = 0; i < book.length; i++) {
            String id = book[i].getBookID();
            String title = book[i].getTitle();

            if (id.equals(wantB) || title.equals(wantB)) {
                found = true;

                if (book[i].getStatus() == 'A') {
                    book[i].updateStatus();
                    System.out.println(wantB + " can borrow.");
                } else {
                    System.out.println(wantB + " is borrowing. Sorry!");
                }
                break; // เจอหนังสือแล้ว หยุดวนลูปได้เลย
            }
        }

        if (!found) {
            System.out.println("Sorry, this book cannot be found in our library.");
        }
    }

    public void returnBook(String wantB) {
        boolean found = false;

        for (int i = 0; i < book.length; i++) {
            String id = book[i].getBookID();
            String title = book[i].getTitle();

            if (id.equals(wantB) || title.equals(wantB)) {
                found = true;

                if (book[i].getStatus() == 'U') {
                    book[i].updateStatus();
                    System.out.println(wantB + " has been returned.");
                } else {
                    System.out.println(wantB + " is already available.");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Sorry, this book cannot be found in our library.");
        }
    }

    public void showAllBook() {
        for (int i = 0; i < book.length; i++) {
            System.out.println(book[i]); // เรียก toString() ของ Book ให้เอง
        }
    }
}