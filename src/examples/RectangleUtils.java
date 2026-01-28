package examples;

public class RectangleUtils {

    public static double area(double x1, double y1, double x2, double y2) {
        return Math.abs((x2 - x1) * (y2 - y1));
    }

    public static double perimeter(double x1, double y1, double x2, double y2) {
        return 2 * Math.abs(x2 - x1) + 2 * Math.abs(y2 - y1);
    }

    public static boolean containsPoint(double x1, double y1, double x2, double y2,
                                        double px, double py) {
        return px >= x1 && px <= x2 && py >= y1 && py <= y2;
    }
}
