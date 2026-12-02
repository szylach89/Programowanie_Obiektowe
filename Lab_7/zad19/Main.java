package zad19;

public class Main {
    static void main() {
        Animal animal = new Dog();

        show(animal); // rozstrzyga kompilator
        animal.sound(); // dynamiczne wiązanie
    }

    static void show(Animal animal) {
        System.out.println("show Animal");
    }

    static void show(Dog dog) {
        System.out.println("show Dog");
    }
}
