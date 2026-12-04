package term2.homework.OOP_Lab2.Wallet;

public class Tester {
    static void main(String[] args) {
        Person Jame = new Person("Jame","Bound");
        Jame.printInfo();

        System.out.println("save money : 1000");
        Jame.saveMoney(1000);
        Jame.printInfo();

        System.out.println("use money 200");
        Jame.useMoney(1000);
        Jame.printInfo();

        System.out.println("Change wallet");
        Wallet chap = new Wallet();
        Jame.changeNewWallet(chap);
        Jame.printInfo();

    }
}
