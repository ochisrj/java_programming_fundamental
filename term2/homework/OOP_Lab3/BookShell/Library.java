package term2.homework.OOP_Lab3.BookShell;

/**
 * คลาส {@code Library} ทำหน้าที่จัดการรายการหนังสือในห้องสมุด
 * รองรับการค้นหา การยืม การคืน และการแสดงรายการหนังสือทั้งหมด
 */
public class Library {
    private Book[] book; // อาร์เรย์เก็บหนังสือทั้งหมดในห้องสมุด

    /**
     * สร้างออบเจกต์ห้องสมุดจากอาร์เรย์ของหนังสือ
     *
     * @param book อาร์เรย์ของ {@link Book}
     */
    public Library(Book[] book) {
        this.book = book;
    }

    /**
     * ค้นหาหนังสือจากรหัสหรือชื่อหนังสือ (ไม่สนใจตัวพิมพ์เล็ก-ใหญ่)
     *
     * @param wantB รหัสหนังสือหรือชื่อหนังสือที่ต้องการค้นหา
     * @return ตำแหน่ง index ของหนังสือที่พบ หรือ {@code -1} หากไม่พบ
     */
    public int searchBook(String wantB) {
        // ป้องกันกรณีอาร์เรย์หรือคำค้นหาเป็น null
        if (book == null || wantB == null) {
            return -1;
        }

        for (int i = 0; i < book.length; i++) {
            if (book[i] != null) {
                // เทียบทั้งรหัสหนังสือและชื่อหนังสือ
                if (wantB.equalsIgnoreCase(book[i].getBookID()) || wantB.equalsIgnoreCase(book[i].getTitle())) {
                    return i;
                }
            }
        }
        return -1; // ไม่พบหนังสือที่ตรงกัน
    }

    /**
     * ดำเนินการยืมหนังสือตามรหัสหรือชื่อที่ระบุ
     *
     * @param wantB รหัสหนังสือหรือชื่อหนังสือที่ต้องการยืม
     */
    public void borrowBook(String wantB) {
        int idx = searchBook(wantB);
        if (idx == -1) {
            System.out.println("Sorry, this book cannot be found in our library.");
            return;
        }

        if (book[idx].getStatus() == 'B') {
            System.out.println(wantB + " is borrowing. Sorry!");
        } else {
            book[idx].updateStatus(); // อัปเดตสถานะเป็นถูกยืม ('B')
            System.out.println(wantB + " can borrow.");
        }
    }

    /**
     * ดำเนินการคืนหนังสือตามรหัสหรือชื่อที่ระบุ
     *
     * @param wantB รหัสหนังสือหรือชื่อหนังสือที่ต้องการคืน
     */
    public void returnBook(String wantB) {
        int idx = searchBook(wantB);
        if (idx == -1) {
            System.out.println("Sorry, this book cannot be found in our library.");
            return;
        }

        if (book[idx].getStatus() == 'A') {
            System.out.println(wantB + " is already available.");
        } else {
            book[idx].updateStatus(); // อัปเดตสถานะกลับเป็นว่าง ('A')
            System.out.println(wantB + " has been returned.");
        }
    }

    /**
     * แสดงข้อมูลหนังสือทั้งหมดในห้องสมุด
     */
    public void showAllBook() {
        if (book == null || book.length == 0) {
            System.out.println("No books in the library.");
            return;
        }

        for (int i = 0; i < book.length; i++) {
            System.out.println(book[i].toString());
        }
    }
}