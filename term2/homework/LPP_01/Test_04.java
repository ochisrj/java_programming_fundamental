package term2.homework.LPP_01;
import java.util.Scanner;

public class Test_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // รับค่าเศษส่วนจำนวนแรก (เศษ ส่วน)
        int n1 = sc.nextInt();
        int d1 = sc.nextInt();

        // รับค่าเศษส่วนจำนวนที่สอง (เศษ ส่วน)
        int n2 = sc.nextInt();
        int d2 = sc.nextInt();

        Fraction f1 = new Fraction(n1, d1);
        Fraction f2 = new Fraction(n2, d2);

        // นำเศษส่วนทั้งสองหารกัน (เมธอด divide เรียก makeNewFormat() ให้อัตโนมัติ)
        Fraction result = f1.divide(f2);
        result.print();

        sc.close();
    }
}
