package learn_final;

public class array2d_01 {
    public static void main(String[] args) {
        int[][] table = new int[2][5];

        for(int i = 0 ; i < table.length; i++)
        {
            for(int j = 0 ; j < table[i].length; j++)
            {
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }
    }
}
