package term2.homework.OOP_Lab3.BookShell;

/**
 * คลาส {@code Book} ใช้เก็บข้อมูลของหนังสือแต่ละเล่มในห้องสมุด
 * เช่น รหัสหนังสือ ชื่อหนังสือ ผู้แต่ง และสถานะการยืม ('A' = ว่าง, 'B' = ถูกยืม)
 */
public class Book {
    private String bookID; // รหัสหนังสือ
    private String title;  // ชื่อหนังสือ
    private String author; // ชื่อผู้แต่ง
    private char status;   // 'A' (Available) 'B' (Borrowed)

    /**
     * สร้างออบเจกต์หนังสือใหม่ โดยตั้งค่าสถานะเริ่มต้นเป็นว่าง ('A')
     *
     * @param bookID รหัสหนังสือ
     * @param title  ชื่อหนังสือ
     * @param author ชื่อผู้แต่ง
     */
    public Book(String bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.status = 'A'; // เริ่มต้นให้หนังสือพร้อมให้ยืม (Available)
    }

    /**
     * ดึงรหัสหนังสือ
     *
     * @return รหัสหนังสือ
     */
    public String getBookID() {
        return bookID;
    }

    /**
     * ดึงสถานะแบบตัวอักษรเดียว ('A' หรือ 'B')
     *
     * @return สถานะของหนังสือ
     */
    public char getStatus() {
        return status;
    }

    /**
     * ดึงชื่อหนังสือ
     *
     * @return ชื่อหนังสือ
     */
    public String getTitle() {
        return title;
    }

    /**
     * สลับสถานะการยืมของหนังสือ
     * หากเป็น 'A' จะเปลี่ยนเป็น 'B' และหากเป็น 'B' จะเปลี่ยนกลับเป็น 'A'
     */
    public void updateStatus() {
        if (this.status == 'A') {
            this.status = 'B'; // เปลี่ยนเป็นถูกยืม
        } else {
            this.status = 'A'; // เปลี่ยนกลับเป็นว่าง
        }
    }

    /**
     * แปลงสถานะหนังสือเป็นข้อความภาษาอังกฤษสำหรับแสดงผล
     *
     * @return {@code "Available"} หากว่าง หรือ {@code "Borrowed"} หากถูกยืม
     */
    public String checkStatus() {
        return (status == 'A') ? "Available" : "Borrowed";
    }

    /**
     * คืนค่าข้อความสรุปข้อมูลของหนังสือเล่มนี้
     *
     * @return ข้อความแสดงรหัส ชื่อ ผู้แต่ง และสถานะ
     */
    @Override
    public String toString() {
        return  "ID: " + bookID +
                " | Title: " + title +
                " | Author: " + author +
                " | Status: " +
                checkStatus();
    }
}