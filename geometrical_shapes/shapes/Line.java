package geometrical_shapes.shapes;
import java.awt.Color;

import geometrical_shapes.*;

public class Line implements Drawable {
    Point start;
    Point end;
    Color color;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
        this.color = new Color(255, 255, 255);
    }

    public void draw(Displayable image) {
        int dx = this.end.x - this.start.x;
        int dy = this.end.y - this.start.y;

        int steps = Math.max(Math.abs(dx), Math.abs(dy));

        float xInc = dx / (float) steps;
        float yInc = dy / (float) steps;

        float x = this.start.x;
        float y = this.start.y;

        for (int i = 0; i <= steps; i++) {
            image.display(Math.round(x), Math.round(y), this.color);
            x += xInc;
            y += yInc;
        }
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}
