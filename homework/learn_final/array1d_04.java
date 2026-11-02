package learn_final;

public class array1d_04 {
    public static void main(String[] args) {
        int[] x = {7, 9, -1, 4, 12, 9, 3, 2, -7, 2, 1, 9, -15, 24, 11, 13};
        int odd = 0;
        int nodd = 0;

        for(int i : x)
        {
            
            if(i % 2 == 0)            
            {
                odd++;
            }
            else{
                nodd++;
            }
        }

        System.out.println("odd : " + odd + " " + "not odd : " + nodd);

    }
}
