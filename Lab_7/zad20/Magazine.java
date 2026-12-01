package zad20;

public class Magazine extends LibraryItem{
    private String typ_magazynu;

    public Magazine(int id, String title, String typ_magazynu) {
        super(id, title);
        this.typ_magazynu = typ_magazynu;
    }

    public String getTyp_magazynu() {
        return typ_magazynu;
    }

    @Override
    public int getLoanDays() {
        return 7;
    }
}
