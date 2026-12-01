package zad20;

public class BoardGame extends LibraryItem{
    private final int MAX_ILOSC_GRACZY;

    public BoardGame(int id, String title, int MAX_ILOSC_GRACZY) {
        super(id, title);
        this.MAX_ILOSC_GRACZY = MAX_ILOSC_GRACZY;
    }

    public int getMAX_ILOSC_GRACZY() {
        return MAX_ILOSC_GRACZY;
    }

    @Override
    public int getLoanDays() {
        return 14;
    }
}
