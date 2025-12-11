package day8;

import java.util.Scanner;

class Point {
    double x;
    double y;

    // Constructor
    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
}

class Line {
    Point start;
    Point end;
    // Constructor
    Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    // Method to calculate length
    double length() {
        return Math.sqrt(Math.pow(end.x - start.x, 2) + Math.pow(end.y - start.y, 2));
    }
}

public class LineComparisonProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Line Comparison Computation Program");

        // Input for first point
        System.out.println("Enter x1 and y1 for the first point:");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        // Input for second point
        System.out.println("Enter x2 and y2 for the second point:");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        // Create Points
        Point p1 = new Point(x1, y1);
        Point p2 = new Point(x2, y2);

        // Create Line
        Line line = new Line(p1, p2);

        // Calculate and display length
        System.out.println("Length of the line = " + line.length());
    }
}
