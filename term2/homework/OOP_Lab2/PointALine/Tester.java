package term2.homework.OOP_Lab2.PointALine;

import java.util.Scanner;

public class Tester {
    static void main(String[] args) {
        Scanner lsa = new Scanner(System.in);
        Point P1 = new Point(1,1);
        Point P2 = new Point(5,5);

        System.out.println(P1.toString());
        System.out.println(P2.toString());

        Line LineA = new Line(P1,P2);
        System.out.println("Line A : " + LineA.toString());
        System.out.printf("Distance : %.2f\n",LineA.distance());

        P1.setLocation(2,2);
        System.out.println("Line A : " + LineA.toString());
        System.out.printf("Distance : %.2f\n",LineA.distance());

        System.out.println("-------------------------------------------------------------------------");

        Line LineB = new Line(2,3,2,5);
        System.out.println("Line B : " + LineB.toString());
        System.out.printf("Distance : %.2f\n",LineB.distance());

        System.out.print("Input start point x and y : ");
        int xStart = lsa.nextInt();
        int yStart = lsa.nextInt();
        System.out.print("Input end point x and y : ");
        int xEnd = lsa.nextInt();
        int yEnd = lsa.nextInt();
        Line LineC = new Line(xStart,yStart,xEnd,yEnd);
        System.out.println("Line C : " + LineC.toString());
        System.out.printf("Distance : %.2f\n",LineC.distance());

        String longestLine;
        if (LineA.distance() >= LineB.distance() && LineA.distance() >= LineC.distance()) {
            longestLine = "Line A";
        } else if (LineB.distance() >= LineA.distance() && LineB.distance() >= LineC.distance()) {
            longestLine = "Line B";
        } else {
            longestLine = "Line C";
        }
        System.out.println("The longest line is "+ longestLine);

    }

}
