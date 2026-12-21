package term2.homework.LPP_01;
import  java.util.Scanner;
public class Test_07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // รับจำนวนเศษส่วน N
        int n = sc.nextInt();
        Fraction sum = new Fraction();
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            int den = sc.nextInt();

            Fraction f = new Fraction(num, den);
            sum = sum.add(f);
        }

        sum.print();
    }
}
