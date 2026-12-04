package term2.homework.OOP_Lab2.PointALine;

public class Line {
    private Point start;
    private Point end;

    public Line(){
        this.start = new Point();
        this.end = new Point();
    }

    public Line(Point start,Point end){
        this.start = start;
        this.end = end;
    }

    public Line(int xStart,int yStart,int xEnd,int yEnd){
        this.start = new Point(xStart,yStart);
        this.end = new Point(xEnd,yEnd);
    }

    public void setStartPoint(Point start) {
        this.start = start;
    }

    public void setEndPoint(Point end){
        this.end = end;
    }

    public Point getStartPoint(){
        return start;
    }

    public Point getEndPoint(){
        return end;
    }

    public double distance(){
        double sec1 = end.getX() - start.getX();
        double sec2 = end.getY() - start.getY();

        return Math.sqrt(Math.pow(sec1 , 2) + Math.pow(sec2,2));
    }

    @Override
    public String toString(){
//        return "Line [start = point ( x = " + start.getX() + ", y = " + start.getY() + "), end = point ( x = " + end.getX()+" , y = " + end.getY() + ") ]";
        return "Line " + "[start = " + start + ", end = "+ end + "]";
    }

}
