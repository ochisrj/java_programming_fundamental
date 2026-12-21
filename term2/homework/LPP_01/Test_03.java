package term2.homework.LPP_01;
import java.util.Scanner;

public class Test_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // รับค่าเศษส่วนที่ 1
        int n1 = sc.nextInt();
        int d1 = sc.nextInt();

        // รับค่าเศษส่วนที่ 2
        int n2 = sc.nextInt();
        int d2 = sc.nextInt();

        Fraction f1 = new Fraction(n1, d1);
        Fraction f2 = new Fraction(n2, d2);

        Fraction result = f1.multiply(f2);
        result.print();

        sc.close();

    }
}
