package practice.task1;

import java.util.Scanner;

public class TestPoint {
    public static void main(String[] args) {
        Point[] points = {
                new Point(1, 2),
                new Point(3, 4),
                new Point(5, 6),
                new Point(7, 8),
                new Point(9, 10),
                new Point(1, 2),
                new Point(2, 2),
                new Point(1, 2)
        };

        Point center = new Point(1, 2);
        double radius = 5;
        System.out.println("Точки, що потрапляють у коло з центром у точці (1, 2) та\n" +
                "радіусом 5.");
        for (int i = 0; i < points.length; i++) {
            if(points[i].isInsideCircle(center, radius)) {
                System.out.println(points[i]);
            }
        }

        Scanner scanner = new Scanner(System.in);
        double x = scanner.nextDouble();
        double y = scanner.nextDouble();
        Point input = new Point(x, y);

        int count = 0; //кількість точок у масиві рівних заданій

        for(Point point : points) {
            if(input.equals(point)) {
                count++;
            }
        }
        System.out.println("Kількість точок у масиві рівних заданій: " + count);
    }
}
