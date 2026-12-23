package zad5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    static void main() {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Jan Kowalski", 20));
        students.add(new Student("Tomasz Nowak", 30));
        students.add(new Student("Jarosław Kowal", 15));
        students.add(new Student("Anna Szpak", 17));
        students.add(new Student("Andrzej Korek", 17));

        Comparator<Student> rosnaco = Comparator.comparingInt(Student::getPoints);
        Comparator<Student> malejaco = rosnaco.reversed();
        Comparator<Student> nazwa = Comparator.comparing(Student::getName);
        Comparator<Student> nazwaPkt = rosnaco.thenComparing(nazwa);

        students.sort(rosnaco);
        students.forEach(System.out::println);

        students.sort(malejaco);
        students.forEach(System.out::println);

        students.sort(nazwa);
        students.forEach(System.out::println);

        students.sort(nazwaPkt);
        students.forEach(System.out::println);
    }
}
