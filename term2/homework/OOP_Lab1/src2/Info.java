package term2.homework.OOP_Lab1.src2;

public class Info {
    String name;
    String nick_name;
    int age;
    int height;

    Info(){
        String name = "Unknown";
        String nick_name = "Unknown";
        int age = 0;
        int height = 0;
    }

    Info(String n,String Nn,int a,int h){
        name = n;
        nick_name = Nn;
        age = a;
        height = h;
    }

    public void PrintInfo(){
        System.out.println(name);
        System.out.println(nick_name);
        System.out.println(age);
        System.out.println(height);
    }
}
