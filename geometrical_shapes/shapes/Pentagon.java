package geometrical_shapes.shapes;
import java.awt.Color;
import geometrical_shapes.Displayable;
import geometrical_shapes.Drawable;

public class Pentagon implements Drawable {
    Point p1;
    Point p2;
    Point p3;
    Point p4;
    Point p5;
    Color color;

    public Pentagon(Point p1, Point p2, Point p3, Point p4, Point p5) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.p4 = p4;
        this.p5 = p5;
        this.color = new Color(255, 255, 255);
    
    }

    public void draw(Displayable image) {
        // Draw the five sides of the pentagon
        Line l1 = new Line(this.p1, this.p2);
        Line l2 = new Line(this.p2, this.p3);
        Line l3 = new Line(this.p3, this.p4);
        Line l4 = new Line(this.p4, this.p5);
        Line l5 = new Line(this.p5, this.p1);

        for (Line line : new Line[] { l1, l2, l3, l4, l5 }) {
            line.setColor(color);
            line.draw(image);
        }
    }

    public Color getColor() {
        return this.color;
    }

    public void setColor(Color color) {
        this.color = color;
    }
}