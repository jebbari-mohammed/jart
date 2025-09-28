package geometrical_shapes.rendring;
import java.awt.image.*;
import java.io.File;

import javax.imageio.ImageIO;

import geometrical_shapes.*;

import java.awt.*;

public class Image implements Displayable {
    private java.awt.image.BufferedImage canvas;

    public Image(int w, int h) {
        this.canvas = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
    }

    public void display(int x, int y, Color color) {
        canvas.setRGB(x, y, color.getRGB());
    }

    public void save(String fileName) {
        try {
            ImageIO.write(canvas, "png", new File(fileName));
            System.out.println("image saved into: " + fileName);
        } catch (Exception e) {
            System.err.println("Error :" + e);
        }
    }

    public int getWidth() {
        return canvas.getTileWidth();
    }

    public int getHeight() {
        return canvas.getTileHeight();
    }
}