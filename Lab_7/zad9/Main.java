package zad9;

public class Main {
    static void main() {
        Task t = new Task() {
            int counter = 0;

            @Override
            public void execute() {
                System.out.println(++counter);
            }
        };

        t.execute();
        t.execute();
        t.execute();
        t.execute();
        t.execute();
    }
}
