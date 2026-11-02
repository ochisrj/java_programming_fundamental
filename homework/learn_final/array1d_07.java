package learn_final;

import java.util.Scanner;

public class array1d_07 {
    public static void main(String[] args) {
        Scanner lsa = new Scanner(System.in);
        int[] num = {95, 1, 6, 34, 5, 9, 123, -2, 57, 82, 12, 79, 45, 34, 1};
        int x = lsa.nextInt();
        int upper = 0;
        int lower = 0;
        int inum[];
        for(int i : num)
        {
            if(i > x)
            {
                upper++;
                
            }
            else if(i < x){
                lower++;
            }
        }

        System.out.println("Upper array : " + upper);
        System.out.println("Lower array : " + lower);

    }
}
