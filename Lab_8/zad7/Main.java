package zad7;

public class Main {
    static void main() {
        try {
            showLetter("asdf", "2");
        }
        catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.out.println("Błąd!");
        }

        try {
            showLetter("asdf", "j");
        }
        catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.out.println("Błąd!");
        }

        try {
            showLetter("asdf", "9");
        }
        catch (NumberFormatException | IndexOutOfBoundsException e) {
            System.out.println("Błąd!");
        }
    }

    public static void showLetter(String text, String i) {
        System.out.println(text.charAt(Integer.parseInt(i)));
    }
}
