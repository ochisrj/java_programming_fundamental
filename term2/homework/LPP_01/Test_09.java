package term2.homework.LPP_01;
import  java.util.Scanner;

public class Test_09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int count = input.nextInt();

        if (count > 0) {
            Fraction total = new Fraction(input.nextInt(), input.nextInt()).makeNewFormat();

            int step = 1;
            while (step < count) {
                String op = input.next().toLowerCase();
                Fraction next = new Fraction(input.nextInt(), input.nextInt());

                switch (op) {
                    case "add":
                        total = total.add(next);
                        break;
                    case "minus":
                        total = total.minus(next);
                        break;
                    case "mul":
                        total = total.multiply(next);
                        break;
                    case "div":
                        total = total.divide(next);
                        break;
                }
                step++;
            }

            total.print();
        } else {
            new Fraction().print();
        }

        input.close();
    }
}
