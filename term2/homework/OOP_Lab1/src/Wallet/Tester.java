package term2.homework.OOP_Lab1.src.Wallet;

public class Tester {
    static void main(String[] args) {
        Wallet myWallet = new Wallet();

        System.out.println("I have new wallet");
        myWallet.getCurrentBaht();
        myWallet.putMoney(600);
        myWallet.getCurrentBaht();

        System.out.println("I would like to go shopping mall (use 300 baht)");
        myWallet.getMoney(300);
        myWallet.getCurrentBaht();

        System.out.println("I want to go to watch aquarium (use 180 baht)");
        myWallet.getMoney(180);
        myWallet.getCurrentBaht();

        System.out.println("I want to buy anime model (use 450 baht)");
        myWallet.getMoney(450);
        myWallet.getCurrentBaht();
    }
}
