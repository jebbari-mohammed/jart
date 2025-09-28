package geometrical_shapes.shapes;
import java.awt.Color;
import geometrical_shapes.Displayable;

public class Triangle {
    Point p1;
    Point p2;
    Point p3;
    Color color;

    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.color = new Color(255, 255, 255);
    }

    public void draw(Displayable image) {
        Line l1 = new Line(this.p1, this.p2);
        Line l2 = new Line(this.p2, this.p3);
        Line l3 = new Line(this.p3, this.p1);

        for (Line line : new Line[] { l1, l2, l3 }) {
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
