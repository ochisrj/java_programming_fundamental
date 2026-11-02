package learn_final;

import java.util.Scanner;

public class method_03 {
    public static double findarea(double r) {
        return Math.PI * r * r;
    }
    public static void main(String[] args) {
        Scanner lsa = new Scanner(System.in);
        double radius = lsa.nextDouble();
        double area = findarea(radius);
        System.out.println("area path: " + area);
    }
}
