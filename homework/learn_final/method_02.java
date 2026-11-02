package learn_final;

import java.util.Scanner;

public class method_02 {
    public static int addNumber(int a,int b,int c) {
        return a + b + c;
    }
    public static void main(String[] args) {
        Scanner lsa = new Scanner(System.in);
        int a = lsa.nextInt();
        int b = lsa.nextInt();
        int c = lsa.nextInt();

        System.out.println("summary : " + addNumber(a, b, c));
    }
}
