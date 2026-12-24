package term2.homework.LPP_02;

public class Fraction {
    private int numerator;
    private int denominator;

    public Fraction(){
        this.numerator = 0;
        this.denominator = 0;
    }

    public Fraction(int n,int d){
        setValue(n,d);
    }

    public void setValue(int n,int d){
        this.numerator = n;
        if(d != 0){
            this.denominator = d;
        }
        else{
            this.denominator = 0;
        }
    }

    public int getNumerator(){
        return this.numerator;
    }

    public int getDenominator() {
        return this.denominator;
    }

    public void print(){
        System.out.println(this.numerator + "/" + this.denominator);
    }

    public int gcd(int a,int b){
        a = Math.abs(a);
        b = Math.abs(b);
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public Fraction makeNewFormat() {
        if (this.numerator == 0) {
            return new Fraction(0, 1);
        }
        int g = gcd(this.numerator, this.denominator);
        int newNum = this.numerator / g;
        int newDen = this.denominator / g;
        if (newDen < 0) {
            newNum = -newNum;
            newDen = -newDen;
        }
        return new Fraction(newNum, newDen);
    }

    public Fraction add(Fraction f2){
        return new Fraction();
    }

}
