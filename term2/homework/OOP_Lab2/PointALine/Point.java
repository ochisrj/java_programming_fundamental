package term2.homework.OOP_Lab2.PointALine;

public class Point{
    private int x;
    private int y;

    public Point(){
        int x = 0;
        int y = 0;
    }
    public Point(int x,int y){
        this.x = x;
        this.y = y;
    }

    public void setX(int x){
        this.x = x;
    }

    public int getX(){
        return x;
    }

    public void setY(int y){
        this.y = y;
    }

    public int getY(){
        return y;
    }

    public void setLocation(int x,int y){
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString(){
        return "Point(x = " + x + ", y = " + y + ")";
    }
}