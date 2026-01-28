package examples;

public class Rectangle {
    private final double x1, y1, x2, y2;

    public Rectangle(double x1, double y1, double x2, double y2) {
        this.x1 = Math.min(x1, x2);
        this.y1 = Math.min(y1, y2);
        this.x2 = Math.max(x1, x2);
        this.y2 = Math.max(y1, y2);
    }

    public double area() {
        return Math.abs((x2 - x1) * (y2 - y1));
    }

    public double perimeter() {
        return 2 * Math.abs(x2 - x1) + 2 * Math.abs(y2 - y1);
    }

    public boolean containsPoint(double px, double py) {
        return px >= x1 && px <= x2 && py >= y1 && py <= y2;
    }
}
