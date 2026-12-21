package term2.homework.LPP_01;
import java.util.Scanner;

public class Test_06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n1 = sc.nextInt();
        int d1 = sc.nextInt();

        int n2 = sc.nextInt();
        int d2 = sc.nextInt();

        Fraction f1 = new Fraction(n1, d1);
        Fraction f2 = new Fraction(n2, d2);

        Fraction result = f1.minus(f2);
        result.print();

        sc.close();
    }
}
