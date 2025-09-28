package geometrical_shapes.shapes;
import java.awt.Color;
import geometrical_shapes.Displayable;
import geometrical_shapes.Drawable;
public class Rectangle implements Drawable {
    Point p1;
    Point p2;
    Point p3;
    Point p4;
    Color color;
    public Rectangle(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
        // Initialize p3 and p4 properly to form a rectangle
        this.p3 = new Point(p2.x, p1.y);
        this.p4 = new Point(p1.x, p2.y);
        this.color = new Color(255, 255, 255);
    }
    public void draw(Displayable image) {
        // Draw the four sides of the rectangle
        Line l1 = new Line(this.p1, this.p3);  // Top side
        Line l2 = new Line(this.p3, this.p2);  // Right side
        Line l3 = new Line(this.p2, this.p4);  // Bottom side
        Line l4 = new Line(this.p4, this.p1);  // Left side

        for (Line line : new Line[] { l1, l2, l3, l4 }) {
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
