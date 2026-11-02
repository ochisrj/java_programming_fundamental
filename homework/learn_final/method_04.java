package learn_final;

import java.util.Scanner;

public class method_04 {
    public static double form(double a,double b,double c) {
        double S = (a + b + c) / 2;
        return  Math.sqrt(S * (S - a) * (S - b) * (S - c)); 
    }
    public static void main(String[] args) {
        Scanner lsa = new Scanner(System.in);
        double a = lsa.nextDouble();
        double b = lsa.nextDouble();
        double c = lsa.nextDouble();
        double res = form(a, b, c);
        System.out.printf("result : %.2f" , res);
    }
}
