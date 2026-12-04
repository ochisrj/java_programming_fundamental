package term2.homework.OOP_Lab2.Wallet;

public class Wallet {
    private int balance;

    public Wallet() {
        this.balance = 0;
    }

    public Wallet(int balance) {
        this.balance = Math.max(0, balance);
    }

    public int getBalance() {
        return balance; // ดฟดฟ
    }

    public void putMoney(int money) {
        if (money > 0) {
            this.balance += money;
        }
    }

    public void getMoney(int money) {
        if (money > 0 && money <= this.balance) {
            this.balance -= money;
        } else {
            System.out.println("Money isnt enough");
        }
    }
}