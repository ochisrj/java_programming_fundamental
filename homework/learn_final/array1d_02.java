package learn_final;

public class array1d_02 {
    public static void main(String[] args) {
        int[] m = new int[1000];

        for(int i : m)
        {
            m[i] = i + 1;
            System.out.println(m[i]);
        }
    }
}
