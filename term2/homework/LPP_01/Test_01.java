//จงเขียนโปรแกรมรับเลขจำนวนเต็ม 2 จำนวน คือ ค่าเศษ และ ค่าส่วน หลังจากนั้นทำการสร้างอ็อบเจกต์จากคลาสเศษส่วนด้วยค่าของเศษและส่วนที่รับค่ามา ผ่านคอนสตัคเตอร์หรือเมธอด setValue ก็ได้ หลังจากนั้นให้ทำการแสดงค่าของเศษส่วนผ่านเมธอด print
//
//ข้อมูลนำเข้า
//      เลขจำนวนเต็ม 2 จำนวน คือ เศษ และ ส่วน
//ข้อมูลส่งออก
//      แสดงค่าเศษส่วน ดังตัวอย่าง

package term2.homework.LPP_01;

import java.util.Scanner;

public class Test_01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int d = input.nextInt();

        Fraction a = new Fraction(n,d);
        a.print();
        input.close();

    }
}
