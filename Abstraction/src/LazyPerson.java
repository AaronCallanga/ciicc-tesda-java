public class LazyPerson extends Person {
    public LazyPerson(String name) {
        super(name);
    }

    @Override
    void eat() {
        System.out.println("Lazy " + name + " is eating");
    }

    @Override
    void exercise() {
        System.out.println("Lazy " + name + " is exercising");
    }
}
