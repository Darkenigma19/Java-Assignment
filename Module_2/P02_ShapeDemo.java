import shapes.Circle;
import shapes.Rectangle;
import shapes.Shape;

public class P02_ShapeDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 5.0);
        System.out.println(circle.area());
        System.out.println(circle.perimeter());
        System.out.println(rectangle.area());
        System.out.println(rectangle.perimeter());
    }
}
