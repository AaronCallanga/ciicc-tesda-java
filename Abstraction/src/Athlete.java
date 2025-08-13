public class Athlete extends Person {
    public Athlete(String name) {
        super(name);
    }

    @Override
    void eat() {
        System.out.println("Athlete " + name + " is eating");
    }

    @Override
    void exercise() {
        System.out.println("Athlete " + name + " is exercising");
    }
}
