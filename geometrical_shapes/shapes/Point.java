package geometrical_shapes.shapes;
import java.awt.Color;

import geometrical_shapes.*;

public class Point implements Drawable {
    public int x;
    public int y;
    private Color color;

    public Point(int x,int y) {
        this.x=x;
        this.y=y;
        this.color=new Color(255,255,255);
    }

    public void draw(Displayable image) {
        image.display(this.x, this.y, this.color);
    }

    public Color getColor() {
        return this.color;
    }

    public void setColor(Color color) {
        this.color=color;
    }
}