class Shape {
    float radius;
    float length;
    float width;
    public Shape(float radius, float length, float width) {
        this.radius = radius;
        this.length = length;
        this.width = width;
    }
    void circle() {
        System.out.println("Radius of the circle: " + radius);
    }
    void rectangle() {
        System.out.println("Length of the rectangle: " + length);
        System.out.println("Width of the rectangle: " + width);
    }
}
class Circle extends Shape {
    Circle(float radius) {
        super(radius, 0, 0);
    }
    void display() {
        super.circle();
        float area = 3.14159f * radius * radius;
        System.out.println("Area of the circle: " + area);
    }
}
class Rectangle extends Shape {
    Rectangle(float length, float width) {
        super(0, length, width);
    }
    void display() {
        super.rectangle();
        float area = length * width;
        System.out.println("Area of the rectangle: " + area);
    }
}

public class Shapes {
    public static void main(String[] args) {
        Circle c = new Circle(14.0f);
        c.display();
        System.out.println();
        Rectangle r = new Rectangle(5.5f, 5.0f);
        r.display();
    }
}
