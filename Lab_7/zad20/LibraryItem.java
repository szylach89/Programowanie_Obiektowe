package zad20;

public abstract class LibraryItem {
    private int id;
    private String title;
    private static int numberOfItems;
    private static final int MAX_DLUGOSC_TYTULU = 30;

    public LibraryItem(int id, String title) {
        if (id > 0) {
            this.id = id;
        }
        if (title != null && !title.isEmpty() && title.length() <= MAX_DLUGOSC_TYTULU) {
            this.title = title;
        }
        numberOfItems++;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public static int getNumberOfItems() {
        return numberOfItems;
    }

    public abstract int getLoanDays();

    public String getInformation() {
        return title + " - "+ getLoanDays() + " dni";
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + getInformation();
    }
}
