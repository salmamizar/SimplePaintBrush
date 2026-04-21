package shapes;
import java.awt.*;

public class Rectangle extends BaseShape {
    public Rectangle(int x1, int y1, int x2, int y2, Color color, boolean filled, boolean dotted) {
        super(x1, y1, x2, y2, color, filled, dotted);
    }

    @Override
    public void draw(Graphics2D g) {
        g.setColor(color);
        setStrokeStyle(g);
        int x = Math.min(x1, x2);
        int y = Math.min(y1, y2);
        int w = Math.abs(x2 - x1);
        int h = Math.abs(y2 - y1);

        if (isFilled) g.fillRect(x, y, w, h);
        else g.drawRect(x, y, w, h);
    }

    @Override
    public boolean contains(int x, int y) {
        int px = Math.min(x1, x2);
        int py = Math.min(y1, y2);
        int pw = Math.abs(x2 - x1);
        int ph = Math.abs(y2 - y1);
        return new java.awt.Rectangle(px, py, pw, ph).contains(x, y);
    }
}