package shapes;
import java.awt.*;
import java.awt.geom.Line2D;

public class Line extends BaseShape {
    public Line(int x1, int y1, int x2, int y2, Color color, boolean dotted) {
        super(x1, y1, x2, y2, color, false, dotted);
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(color);
        setStrokeStyle(g);
        g.drawLine(x1, y1, x2, y2);
    }

    @Override
    public boolean contains(int x, int y) {
        return Line2D.ptSegDist(x1, y1, x2, y2, x, y) < 5;
    }
}