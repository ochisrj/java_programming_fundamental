package test_final;

public class arr03_test {
    public static void main(String[] args) {
        int[][] table = new int[11][11];

        // สร้างตารางคูณ
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                table[i][j] = i * j;
            }
        }

        // แสดงผล (จัดหน้า %4d)
        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%4d", table[i][j]);
            }
            System.out.println();
        }
    }
}
