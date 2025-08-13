//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Person athlete = new Athlete("Pogi");
        Person lazyPerson = new LazyPerson("Signal Mom");

        athlete.eat();
        athlete.exercise();
        lazyPerson.eat();
        lazyPerson.exercise();
    }
}

// create functional interface logging, only has one log abstract method