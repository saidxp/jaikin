import java.util.ArrayList;
import java.util.List;

public class ChaikinAlgorithm {
    public static List<Point> apply(List<Point> points) {
        if (points.size() <= 2) {
            return new ArrayList<>(points);
        }

        List<Point> newPoints = new ArrayList<>();
        Point start = points.get(0);
        Point end = points.get(points.size() - 1);

        newPoints.add(start);

        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);

            double qx = 0.75 * p1.x + 0.25 * p2.x;
            double qy = 0.75 * p1.y + 0.25 * p2.y;
            double rx = 0.25 * p1.x + 0.75 * p2.x;
            double ry = 0.25 * p1.y + 0.75 * p2.y;

            newPoints.add(new Point(qx, qy));
            newPoints.add(new Point(rx, ry));
        }

        newPoints.add(end);
        return newPoints;
    }
}