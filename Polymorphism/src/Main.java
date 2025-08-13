//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle("CIRCLE", 2);
        Shape rectangle = new Rectangle("RECTANGLE", 5, 5);
        Shape triangle = new Triangle("TRIANGLE", 3, 10);

        circle.calculateArea();
        rectangle.calculateArea();
        triangle.calculateArea();
    }
}