package learn_final;

import java.util.Scanner;

public class array1d_03 {
    public static void main(String[] args) {
        Scanner lsa = new Scanner(System.in);
        int n = lsa.nextInt();
        double[] a = new double[n];
        
        for(int i = 0; i < n; i++)
        {
            System.out.print(i+1 +" : ");
            a[i] = lsa.nextDouble();
        }

        for(int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }

        System.out.println();

    }
}
