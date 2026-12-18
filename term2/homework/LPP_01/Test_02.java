package term2.homework.LPP_01;

import java.util.Scanner;

public class Test_02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int d = input.nextInt();

        Fraction a = new Fraction(n,d);
        Fraction ans = a.makeNewFormat();
        ans.print();
    }
}
