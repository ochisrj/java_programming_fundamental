package term2.homework.OOP_Lab1.src.Dog;

public class Dog {
    String name;
    String breed;

    public Dog(){
        name = "UNKNOWN";
        breed = "UNKNOWN";
    }

    Dog(String n , String b){
        this.name = n;
        this.breed = b;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setBreed(String breed){
        this.breed = breed;
    }

    public String getName(){
        return name;
    }
    public String getBreed(){
        return breed;
    }

    void makeSound(){
        System.out.println("Boc Boc Boc");
    }

}
