package zad14;

public class Student extends Person {

    private int albumNumber;

    // konstruktor Student bez argumentów nie istnieje, trzeba dodać super() i zmienną name
    public Student(String name, int albumNumber) {
        super(name);
        this.albumNumber = albumNumber;
    }

    @Override
    public void identify() {
        System.out.println(
                getName()
                        + " / "
                        + albumNumber
        );
    }
}
