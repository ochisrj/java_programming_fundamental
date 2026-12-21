
package term2.homework.LPP_01;

public class Fraction {
    private int num;
    private int den;

    public Fraction() {
        this.num = 0;
        this.den = 1;
    }

    public Fraction(int n, int d) {
        setValue(n,d);
    }

    void setValue(int n, int d) {
        this.num = n;
        this.den = d;
    }

    public int getNum() {
        return num;
    }

    public int getDen() {
        return den;
    }

    public void print(){
        System.out.println(num + "/" + den);
    }

    public boolean isEqual(Fraction f2) {
        Fraction a = this.makeNewFormat();
        Fraction b = f2.makeNewFormat();
        return a.num == b.num && a.den == b.den;
    }

    private int gcd(int a,int b){
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public Fraction makeNewFormat() {
        if (den == 0) {
            return new Fraction(num, den);
        }
        if (num == 0) {
            return new Fraction(0, 1);
        }

        int g = gcd(num, den);
        int newNum = num / g;
        int newDen = den / g;

        if (newDen < 0) {
            newNum = -newNum;
            newDen = -newDen;
        }

        return new Fraction(newNum, newDen);
    }

    public Fraction add(Fraction f2) {
        int newNum = (this.num * f2.den) + (f2.num * this.den);
        int newDen = this.den * f2.den;
        return new Fraction(newNum, newDen).makeNewFormat();
    }

    public Fraction minus(Fraction f2) {
        int newNum = (this.num * f2.den) - (f2.num * this.den);
        int newDen = this.den * f2.den;
        return new Fraction(newNum, newDen).makeNewFormat();
    }

    public Fraction multiply(Fraction f2) {
        int newNum = this.num * f2.num;
        int newDen = this.den * f2.den;
        return new Fraction(newNum, newDen).makeNewFormat();
    }

    public Fraction divide(Fraction f2) {
        int newNum = this.num * f2.den;
        int newDen = this.den * f2.num;
        return new Fraction(newNum, newDen).makeNewFormat();
    }
}



