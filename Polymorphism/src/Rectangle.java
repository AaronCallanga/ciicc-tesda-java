public class Rectangle extends Shape{
    int length;
    int width;

    public Rectangle(String type, int length, int width) {
        super(type);
        this.length = length;
        this.width = width;
    }

    @Override
    void calculateArea() {
        super.calculateArea();
        area = length * width;
        System.out.println(type + " area = " + area);
    }
}
