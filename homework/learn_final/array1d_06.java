package learn_final;

public class array1d_06 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int[] b = {1, 4, 6, 8, 10, 12};

        int[] ab = new int[a.length + b.length];

        for(int i = 0; i < a.length; i++)
        {
            ab[i] = a[i];
        }
        
        for(int i = 0; i < b.length;i++)
        {
            ab[a.length + i] = b[i];
        }   
        for(int value : ab)
        {
            System.out.print(value+ " ");
        }
    }
}
