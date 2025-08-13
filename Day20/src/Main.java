//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog("Pogio", 25, "Askal");
        Animal cat = new Cat("Prince", 25, "Black");

        dog.displayInfo();
        cat.displayInfo();
    }
}

