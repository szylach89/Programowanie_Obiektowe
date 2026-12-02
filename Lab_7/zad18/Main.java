package zad18;

public class Main {
    static void main() {
        Box a = new Box(10); // a = 10
        Box b = a; // b = a = 10
        Box c = new Box(a.value); // c = 10 (ale inne od a)

        b.value = 20; // b = a = 20
        c.value = 30; // c = 30

        System.out.println(a.value); // 20
        System.out.println(b.value); // 20
        System.out.println(c.value); // 30
        System.out.println(a == b); // True, a i b wskazuję na ten sam obiekt
        System.out.println(a == c); // False, a i c wskazują na 2 różne obiekty
    }
}

/*
a, b ---> Box(value = 20)
c ---> Box(value = 30)
 */
