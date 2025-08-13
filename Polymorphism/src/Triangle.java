public class Triangle extends Shape{
    int base;
    int height;

    public Triangle(String type, int base, int height) {
        super(type);
        this.base = base;
        this.height = height;
    }

    @Override
    void calculateArea() {
        super.calculateArea();
        area = (base * height) / 2;
        System.out.println(type + " area = " + area);
    }
}
