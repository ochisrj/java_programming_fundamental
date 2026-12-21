package term2.homework.LPP_01;
import java.util.Scanner;

public class Test_10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Fraction f1 = new Fraction(input.nextInt(), input.nextInt());
        Fraction f2 = new Fraction(input.nextInt(), input.nextInt());

        System.out.println(f1.isEqual(f2));

        input.close();
    }
}
