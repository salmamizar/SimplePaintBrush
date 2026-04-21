package shapes;
import java.awt.Graphics2D;

public interface MyShape {
    void draw(Graphics2D g);
    boolean contains(int x, int y);
}