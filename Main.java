
import java.awt.Color;

import geometrical_shapes.rendring.Image;
import geometrical_shapes.shapes.Point;
import geometrical_shapes.shapes.Triangle;
import geometrical_shapes.shapes.Rectangle;
import geometrical_shapes.shapes.Pentagon;

interface Displayable {
    void display(int x, int y, Color color);
    void save(String string);
}

interface Drawable {
    void draw(Displayable displayable);
    Color getColor();
}

public class Main {
    public static void main(String[] args) {
        Image image = new Image(1000, 1000);
        Rectangle rectangle = new Rectangle(new Point(50, 50), new Point(300, 200));
        rectangle.draw(image);
        Triangle triangle = new Triangle(new Point(100, 100), new Point(900, 900), new Point(100, 900));
        triangle.draw(image);
        
        // Create a pentagon with 5 specific points
        Pentagon pentagon = new Pentagon(
            new Point(500, 300),
            new Point(600, 350),
            new Point(580, 450),
            new Point(420, 450),
            new Point(400, 350)
        );
        
        pentagon.draw(image);

        // for (int i = 0; i < 50; i++) {
        //     Circle circle = Circle.random(image.getWidth(), image.getHeight());
        //     circle.draw(image);
        // }
        image.save("image.png");
    }
}