package term2.ClassAndObj;

public class Main {
    static class Person{
        String name;
        int age;

        public Person(){
            name = "UNKNOW";
            age = 0;
        }

        public String getName(){
            return name;
        }
        public int getAge(){
            return age;
        }
        public void setName(String s){
            name = s;
        }
    }

    public static void main(String[] args){
        Person p1 = new Person();
        p1.name = "nigga";
        p1.age = 25;
        // System.out.println(p1.name);
        // System.out.println(p1.age);
        
        System.out.println(p1.name);
        System.out.println(p1.age);

        if(p1.age >= 18){
            System.out.println("comple no sage");
        }


    }
    
}
