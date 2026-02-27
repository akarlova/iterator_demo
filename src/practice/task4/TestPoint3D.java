package practice.task4;

import practice.task1.Point;


public class TestPoint3D {
    public static void main(String[] args) {
        Point[] points = {
                new Point(1, 2),
                new Point(3, 4),
                new Point(5, 6),
                new Point3D(7, 8, 9)
        };

        for (Point p : points) {
            System.out.println(p);
        }

        Point p2D = new Point(6, 12);
        Point3D p3D = new Point3D(6,12,4);
        System.out.println(p2D.equals(p3D));//true, we use equals() of the parent-class
        System.out.println(p3D.equals(p2D));//false
    }
}
