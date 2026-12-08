import java.io.Serializable;
import java.util.Comparator;

interface Drawable {
    void draw();
}

abstract class Shape implements Drawable, Serializable {
    private static final long serialVersionUID = 1L;
    protected String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    public abstract double calcArea();

    @Override
    public String toString() {
        return "Shape, color: " + shapeColor;
    }
}

class Rectangle extends Shape {
    private static final long serialVersionUID = 1L;
    private double a, b;

    public Rectangle(String shapeColor, double a, double b) {
        super(shapeColor);
        this.a = a;
        this.b = b;
    }

    @Override
    public double calcArea() {
        return a * b;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle");
    }

    @Override
    public String toString() {
        return String.format("Rectangle [Color: %-6s | Sides: %.1f, %.1f | Area: %.2f]", shapeColor, a, b, calcArea());
    }
}

class Triangle extends Shape {
    private static final long serialVersionUID = 1L;
    private double base, height;

    public Triangle(String shapeColor, double base, double height) {
        super(shapeColor);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return 0.5 * base * height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Triangle");
    }

    @Override
    public String toString() {
        return String.format("Triangle  [Color: %-6s | Base: %.1f, H: %.1f | Area: %.2f]", shapeColor, base, height, calcArea());
    }
}

class Circle extends Shape {
    private static final long serialVersionUID = 1L;
    private double radius;

    public Circle(String shapeColor, double radius) {
        super(shapeColor);
        this.radius = radius;
    }

    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle");
    }

    @Override
    public String toString() {
        return String.format("Circle    [Color: %-6s | Radius: %.1f      | Area: %.2f]", shapeColor, radius, calcArea());
    }
}


class AreaComparator implements Comparator<Shape> {
    @Override
    public int compare(Shape s1, Shape s2) {
        return Double.compare(s1.calcArea(), s2.calcArea());
    }
}

class ColorComparator implements Comparator<Shape> {
    @Override
    public int compare(Shape s1, Shape s2) {
        return s1.getShapeColor().compareTo(s2.getShapeColor());
    }
}
