package zad14;

public class Person {

    private String name;

    public Person(String name) {
        this.name = name;
    }

    protected String getName() {
        return this.name;
    }

    // metody final nie można nadpisywać, usuwam final
    public void identify() {
        System.out.println(
                "Person: " + this.name
        );
    }
}