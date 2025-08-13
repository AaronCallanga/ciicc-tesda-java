public class Circle extends Shape {

    int radius;

    public Circle(String type, int radius) {
        super(type);
        this.radius = radius;
    }

    @Override
    void calculateArea() {
        super.calculateArea();
        area = Math.PI * Math.pow(radius, 2);
        System.out.println(type + " area = " + area);
    }
}
