package lt.vcd;

public class Linetest {
    public static void main(String[] args) {
        Line defaultLine = new Line();
        System.out.println(defaultLine);
        System.out.println("Default length: " + defaultLine.getLength());

        Point start = new Point(0, 0);
        Point end = new Point(3, 4);
        Line customLine = new Line(start, end);
        System.out.println(customLine);
        System.out.println("Custom length: " + customLine.getLength());

        customLine.setP1(new Point(1, 2));
        customLine.setP2(new Point(4, 6));
        System.out.println("Updated start: " + customLine.getP1() + ", end: " + customLine.getP2());
        System.out.println("Updated line: " + customLine);
        System.out.println("Updated length: " + customLine.getLength());
    }
}