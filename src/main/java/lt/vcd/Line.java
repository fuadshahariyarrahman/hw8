package lt.vcd;

public class Line {
    private Point p1;
    private Point p2;

    // Default constructor: initializes p1 and p2 at the origin (0, 0)
    public Line() {
        this.p1 = new Point(0, 0);
        this.p2 = new Point(0, 0);
    }

    // Parameterized constructor: accepts two Point objects
    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    // Getters and setters for p1 and p2
    public Point getP1() {
        return p1;
    }

    public void setP1(Point p1) {
        this.p1 = p1;
    }

    public Point getP2() {
        return p2;
    }

    public void setP2(Point p2) {
        this.p2 = p2;
    }

    // Override toString() to display start and end points
    @Override
    public String toString() {
        return "Line[start=" + p1 + ", end=" + p2 + "]";
    }

    // Calculate Euclidean distance between p1 and p2
    public double getLength() {
        double dx = (double) p2.getX() - p1.getX();
        double dy = (double) p2.getY() - p1.getY();
        return Math.hypot(dx, dy);
    }
}