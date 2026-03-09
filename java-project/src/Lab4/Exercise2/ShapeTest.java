package Lab4.Exercise2;

import java.util.ArrayList;
import java.util.List;


public class ShapeTest {

    public static void drawAll(List<? extends Shape> shapes) {
        for (Shape shape : shapes) {
            shape.draw();
        }
    }

    public static void main(String[] args) {
        ArrayList<Shape> rectangles = new ArrayList<>();
        rectangles.add(new Rectangle(4, 5));
        rectangles.add(new Rectangle(2.5, 3.5));

        ArrayList<Circle> circles = new ArrayList<>();
        circles.add(new Circle(3));
        circles.add(new Circle(1.5));

        drawAll(rectangles);

        drawAll(circles);

        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Rectangle(4, 5));
        shapes.add(new Circle(3));
        shapes.add(new Rectangle(2.5, 3.5));
        shapes.add(new Circle(1.5));

        drawAll(shapes);
    }
}
