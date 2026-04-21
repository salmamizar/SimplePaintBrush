package shapes;
import java.awt.*;

public abstract class BaseShape implements MyShape {
    protected int x1, y1, x2, y2;
    protected Color color;
    protected boolean isFilled, isDotted;

    public BaseShape(int x1, int y1, int x2, int y2, Color color, boolean filled, boolean dotted) {
        this.x1 = x1; this.y1 = y1;
        this.x2 = x2; this.y2 = y2;
        this.color = color;
        this.isFilled = filled;
        this.isDotted = dotted;
    }

    protected void setStrokeStyle(Graphics2D g2) {
        if (isDotted) {
            float[] dash = {10.0f};
            g2.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10.0f, dash, 0.0f));
        } else {
            g2.setStroke(new BasicStroke(2));
        }
    }
}