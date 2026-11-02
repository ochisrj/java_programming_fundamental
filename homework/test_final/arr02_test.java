//ใช้ array ขนาด 100 เพื่อหาจำนวนเฉพาะทั้งหมดที่อยู่ระหว่าง 2–100 ด้วยวิธี Sieve of Eratosthenes แล้วแสดงผลทีละตัวในแนวนอน
package test_final;

public class arr02_test {
    public static void main(String[] args) {
        int n = 50;
        boolean[] isPrime = new boolean[n + 1];
        for(int i = 2; i <= n; i++){
            isPrime[i] = true;
        }
        for(int i = 2; i * i <= n;i++){
            if(isPrime[i]){
                for(int j = i*i ; j <= n; j += i){
                    isPrime[j] = false;
                }
            }
        }
        
        System.out.print("prime number : ");
        for(int i = 2; i <= n; i++){
            if(isPrime[i]) System.out.print(i + " ");
        }

    }
}