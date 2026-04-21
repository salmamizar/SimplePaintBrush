package shapes;
import java.awt.*;
import java.util.ArrayList;

public class FreeHand implements MyShape {
    private ArrayList<Point> points = new ArrayList<>();
    private Color color;

    public FreeHand(Color color) {
        this.color = color;
    }

    public void addPoint(int x, int y) {
        points.add(new Point(x, y));
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(color);
        g.setStroke(new BasicStroke(2, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        for (int i = 1; i < points.size(); i++) {
            g.drawLine(points.get(i - 1).x, points.get(i - 1).y, points.get(i).x, points.get(i).y);
        }
    }

    @Override
    public boolean contains(int x, int y) {
        for (Point p : points) {
            if (p.distance(x, y) < 10) return true;
        }
        return false;
    }
}