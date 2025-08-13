public class Shape {

    double area;
    String type;

    public Shape(String type) {
        this.type = type;
    }

    void calculateArea() {
        System.out.println("Calculating area of: " + type );
    };
}
