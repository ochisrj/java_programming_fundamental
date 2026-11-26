package term2.ClassAndObj;

public class Car {
    String brand;
    int year;

    // constructor
    public Car(){
        this.brand = "toyota";
        this.year = 2025;
    }

    public Car(String brand, int year){
        this.brand = brand;
        this.year = year;
    }
    
    public void display(){
        System.out.println(brand + " " + year);
    }

    public static void main(String[] args) {
        Car car1 = new Car();
        Car car2 = new Car("honda",2026);
        Car car3 = new Car("ISUZU",2027);
        car1.display();
        car2.display();
        car3.display();
    }
}
