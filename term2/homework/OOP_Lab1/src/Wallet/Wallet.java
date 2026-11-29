package term2.homework.OOP_Lab1.src.Wallet;

public class Wallet {
    int money;

    public Wallet(){
        this.money = 0;
    }

    public int getCurrentBaht(){
        System.out.println("Current wallet have : " + this.money + " Baht");
        return money;
    }

    public void putMoney(int money){
        if(money > 0){
            this.money += money;
        }
        System.out.println("I put " + money + " baht to wallet");
    }

    public void getMoney(int money){
        if(this.money >= money){
            this.money -= money;
            System.out.println("You get money " + money + " Baht");
        }
        else{
            System.out.println("Cant get money, because you poor");
        }
        System.out.println("Your money in wallet : " + this.money);
    }


}
