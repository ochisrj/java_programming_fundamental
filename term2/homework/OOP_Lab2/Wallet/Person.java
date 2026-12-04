package term2.homework.OOP_Lab2.Wallet;

public class Person {
    private String firstname;
    private String lastname;
    private Wallet wallet;

    public Person(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.wallet = new Wallet();
    }

    public int checkMoney() {
        return wallet.getBalance();
    }

    public void useMoney(int money) {
        wallet.getMoney(money);
    }

    public void saveMoney(int money) {
        wallet.putMoney(money);
    }

    public void changeNewWallet(Wallet newWallet) {
        // ดึงเงินทั้งหมดจากกระเป๋าใบเดิมมาใส่ใบใหม่ ก่อนเปลี่ยนไปใช้ใบใหม่
        int oldMoney = this.wallet.getBalance();
        this.wallet.getMoney(oldMoney);
        newWallet.putMoney(oldMoney);
        this.wallet = newWallet;

    }

    public void printInfo() {
        System.out.println("name: " + firstname + " " + lastname);
        System.out.println("Wallet: " + wallet.getBalance() + " Baht");
    }
}