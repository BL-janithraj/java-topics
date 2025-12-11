class Point {
    double x, y;
    Point(double x, double y) { this.x = x; this.y = y; }
}

class Line implements Comparable<Line> {
    Point p1, p2;

    Line(Point p1, Point p2) {
        this.p1 = p1; this.p2 = p2;
    }

    double length() {
        return Math.sqrt(Math.pow(p2.x - p1.x, 2) + Math.pow(p2.y - p1.y, 2));
    }

    @Override
    public boolean equals(Object o) {
        Line other = (Line) o;
        return Math.abs(this.length() - other.length()) < 1e-6;
    }

    @Override
    public int compareTo(Line other) {
        double diff = this.length() - other.length();
        if (Math.abs(diff) < 1e-6) return 0;
        return diff > 0 ? 1 : -1;
    }
}

public class SimpleLineProgram {
    public static void main(String[] args) {

        Line line1 = new Line(new Point(0, 0), new Point(3, 4));   // length = 5
        Line line2 = new Line(new Point(1, 1), new Point(4, 5));   // length = 5

        System.out.println("Length of Line 1: " + line1.length());
        System.out.println("Length of Line 2: " + line2.length());

        // equals() check
        System.out.println("Are lines equal? " + line1.equals(line2));

        // compareTo() check
        int result = line1.compareTo(line2);

        if (result == 0)
            System.out.println("Line 1 = Line 2");
        else if (result > 0)
            System.out.println("Line 1 is greater");
        else
            System.out.println("Line 1 is smaller");
    }
}
