package term2.ClassAndObj;

class Question{
    int count;
    public void init(){
        count = 1;
    }

    public int incremen(){
        count = count + 1;
        return count;
    }
}    
    
public class Q3Main {
    public static void main(String[] args) {
        Question p3;
        p3 = new Question();
        p3.init();

        p3.count = p3.incremen() + p3.incremen();
        System.out.println(p3.incremen());
    
    }
}
