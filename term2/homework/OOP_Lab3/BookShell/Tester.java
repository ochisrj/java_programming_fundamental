package term2.homework.OOP_Lab3.BookShell;

import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {
        Book[] books = new Book[5];
        books[0] = new Book("100", "Programming", "John");
        books[1] = new Book("200", "Object-Oriented-Programming", "May");
        books[2] = new Book("300", "Graphic", "Marry");
        books[3] = new Book("400", "Statistics", "Martin");
        books[4] = new Book("500", "Database", "John");
        books[1].updateStatus(); // สมมติว่าเล่มนี้ถูกยืมอยู่

        Library library = new Library(books);
        Scanner input = new Scanner(System.in);

        String choice = "";
        while (!choice.equals("q")) {
            System.out.println("<=== Enter the number what do you want to do ===>");
            System.out.println("1. Borrow a book.");
            System.out.println("2. Return a book.");
            System.out.println("3. Search a book.");
            System.out.println("q. Quit the system.");
            System.out.print("Select = ");
            choice = input.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter [id/title] of book : ");
                String name = input.nextLine();
                library.borrowBook(name);
            } else if (choice.equals("2")) {
                System.out.print("Enter [id/title] of book : ");
                String name = input.nextLine();
                library.returnBook(name);
            } else if (choice.equals("3")) {
                System.out.print("Enter [id/title] of book : ");
                String name = input.nextLine();
                int index = library.searchBook(name);
                if (index != -1) {
                    System.out.println("Found at index " + index + ": " + books[index]);
                } else {
                    System.out.println("Sorry, this book cannot be found in our library.");
                }
            } else if (choice.equals("q")) {
                System.out.println("Bye!");
            } else {
                System.out.println("Invalid selection.");
            }
        }

        input.close();
    }
}
