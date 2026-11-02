//รับคะแนนสอบของนักศึกษา 10 คน เก็บใน array จากนั้นแสดงคะแนนสูงสุด ต่ำสุด และค่าเฉลี่ย พร้อมจำนวนคนที่ผ่าน (≥ 50)
package test_final;

import java.util.Scanner;

public class arr01_test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] scores = new int[10];

        // รับข้อมูล
        for (int i = 0; i < 10; i++) {
            System.out.print("คะแนนคนที่ " + (i+1) + ": ");
            scores[i] = sc.nextInt();
        }

        // ประมวลผล
        int sum = 0, max = scores[0], min = scores[0], pass = 0;
        for (int i = 0; i < 10; i++) {
            sum += scores[i];
            if (scores[i] > max) max = scores[i];
            if (scores[i] < min) min = scores[i];
            if (scores[i] >= 50) pass++;
        }

        // แสดงผล
        System.out.println("max  : " + max);
        System.out.println("min  : " + min);
        System.out.printf("avg   : %.2f%n", (double) sum / 10);
        System.out.println("pass : " + pass);
    }
}
