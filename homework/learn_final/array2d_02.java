package learn_final;

public class array2d_02 {
    public static void main(String[] args) {
        int[][] m = {{0,1,2},{5,7,5}};

        for(int[] i : m)
        {
            for(int j : i)
            {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
