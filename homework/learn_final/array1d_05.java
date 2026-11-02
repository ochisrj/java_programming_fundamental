package learn_final;

import java.util.Scanner;

public class array1d_05 {
    public static void main(String[] args) {
        Scanner lsa = new Scanner(System.in);
        int[] num = {3, 2, 1, 10, 2, 8, 3, 2, 1, 1, 8, 5, 10, 11, 7, 6, 10};
        int x = lsa.nextInt();

        int count = 0;
        for(int i : num)
        {
            if(x == num[i])
            {
                count++;
            }
            else
            {
                count = -1;
            }
        }

        System.out.println(count);
    }
}
