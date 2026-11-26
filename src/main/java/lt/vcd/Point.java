package lt.vcd;
/**
 * Represents a point in a two-dimensional (2D) Cartesian coordinate space
 * with integer coordinates {@code x} and {@code y}.
 */
public class Point {

    /** The x-coordinate of the point in 2D space. */
    private int x;

    /** The y-coordinate of the point in 2D space. */
    private int y;

    /**
     * Constructs a {@code Point} with the specified {@code x} and {@code y} coordinates.
     *
     * @param x the initial x-coordinate
     * @param y the initial y-coordinate
     */
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the x-coordinate of this point.
     *
     * @return the current value of {@code x}
     */
    public int getX() {
        return x;
    }

    /**
     * Updates the x-coordinate of this point.
     *
     * @param x the new x-coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Returns the y-coordinate of this point.
     *
     * @return the current value of {@code y}
     */
    public int getY() {
        return y;
    }

    /**
     * Updates the y-coordinate of this point.
     *
     * @param y the new y-coordinate
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Calculates and returns the Euclidean distance from the origin {@code (0, 0)}
     * to this point using the formula {@code sqrt(x^2 + y^2)}.
     *
     * @return the distance from {@code (0, 0)} to this point
     */
    public double distanceFromOrigin() {
        return Math.sqrt((double) x * x + (double) y * y);
    }

    /**
     * Shifts this point's position by {@code dx} units along the x-axis
     * and {@code dy} units along the y-axis.
     *
     * @param dx the horizontal offset to add to {@code x}
     * @param dy the vertical offset to add to {@code y}
     */
    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    /**
     * Returns a string representation of this point in the format {@code [x;y]}.
     *
     * @return formatted coordinate string {@code [x;y]}
     */
    @Override
    public String toString() {
        return "[" + x + ";" + y + "]";
    }

    /**
     * Calculates and returns the Euclidean distance between this point and
     * another specified {@code Point} {@code p}.
     *
     * @param p the target point to measure distance to
     * @return the distance between this point and {@code p}
     * @throws IllegalArgumentException if {@code p} is {@code null}
     */
    public double distance(Point p) {
        if (p == null) {
            throw new IllegalArgumentException("Target point must not be null.");
        }
        double dx = (double) p.x - this.x;
        double dy = (double) p.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Updates both coordinates of this point to {@code (x, y)}.
     *
     * @param x the new x-coordinate
     * @param y the new y-coordinate
     */
    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }
}