package lt.vcd;
public class Pointtest {
    public static void main(String[] args) {
        // Step 4: Create an object and test initial state & distanceFromOrigin()
        Point p1 = new Point(3, 4);
        System.out.println("Initial p1: " + p1); // Expected: [3;4]
        System.out.println("Distance from origin: " + p1.distanceFromOrigin()); // Expected: 5.0

        // Test getters and setters
        p1.setX(6);
        p1.setY(8);
        System.out.println("Updated via setters: [" + p1.getX() + ";" + p1.getY() + "]"); // Expected: [6;8]
        System.out.println("New distance from origin: " + p1.distanceFromOrigin()); // Expected: 10.0

        // Step 5 & 6: Test translate() and toString()
        Point p2 = new Point(5, 3);
        p2.translate(2, 1);
        System.out.println("Translated p2: " + p2); // Expected: [7;4]

        // Step 7 & 8: Test setLocation() and distance(Point p)
        p1.setLocation(1, 2);
        p2.setLocation(4, 6);
        System.out.println("p1: " + p1 + ", p2: " + p2); // Expected: [1;2], [4;6]
        System.out.println("Distance between p1 and p2: " + p1.distance(p2)); // Expected: 5.0
    }
}