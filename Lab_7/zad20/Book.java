package zad20;

public class Book extends LibraryItem{
    private String gatunek;

    public Book(int id, String title, String gatunek) {
        super(id, title);
        this.gatunek = gatunek;
    }

    @Override
    public int getLoanDays() {
        return 30;
    }
}
