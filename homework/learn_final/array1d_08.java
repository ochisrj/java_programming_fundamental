package learn_final;

public class array1d_08 {
    public static void main(String[] args) {
        int[] num = {95, 1, 6, 34, 5, 9, 123, -2, 57, 82, 12, 79, 45, 34, 1};
        for(int i = 0; i < num.length;i++){
            for(int j = i + 1; j < num.length; j++){
                if(num[i] > num[j]){
                    int temp = num[i];
                    num[i] = num[j];
                    num[i] = temp;
                }
            }
        }

        for(int i = 0; i < num.length;i++){
            System.out.print(num[i] + " ");
        }
    }
}
