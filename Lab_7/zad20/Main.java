package zad20;

public class Main {
    Reservable r = new Reservable() {
        boolean reserved = false;

        @Override
        public void reserve() {
            if (reserved) {
                reserved = true;
            }
            else {
                System.out.println("Już przedmiot zarezerwowany");
            }
        }

        @Override
        public boolean isReserved() {
            return reserved;
        }
    };

    static void main() {
        LibraryItem[] items = {
                new Book(12,"Wiedźmin", "Fantasy"),
                new Magazine(4, "Science", "Naukowy"),
                new BoardGame(20, "Nemesis", 5)
        };

        for (LibraryItem item : items) {
            System.out.println(item);
        }

        System.out.println(LibraryItem.getNumberOfItems());
    }
}
