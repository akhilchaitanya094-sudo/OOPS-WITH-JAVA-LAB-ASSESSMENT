// Driver class demonstrating runtime polymorphism
public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(10, 4),
            new Triangle(8, 6)
        };

        System.out.println("RUNTIME POLYMORPHISM");
        System.out.println("--------------------");

        for (Shape s : shapes) {
            System.out.println(s);
            System.out.println("Area: " + s.area());
            System.out.println("--------------------");
        }
    }
}
