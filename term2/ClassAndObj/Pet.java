package term2.ClassAndObj;

public class Pet {
    int age;
    int height;
    int weight;
    String color;

    void eat(String food){
        System.out.println("pet are now eat " + food);
    }

    void sleep(){
        System.out.println("pet are now sleep");
    }

    void say(){
        System.out.println("pet are saying");
    }

    void printInfo(){
        
    }

    public static void main(String[] args) {
        Pet p1 = new Pet();
        p1.age = 12;
        p1.weight = 60;
        p1.height = 40;
        p1.eat("hee");
    }
}
