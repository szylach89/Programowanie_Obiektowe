package zad17;

public class Main {

    public void saveUser(
            User user
    ) {
        try {
            if (user == null) {
                throw new NullPointerException("user to null");
            }

            if (user.getName() == null) {
                throw new NullPointerException("Użytkownik nie ma imienia");
            }

            database.save(user);

        } catch (NullPointerException e) {
            System.out.println("Błąd w zapsie użytkownika!");
            System.out.println(e.getMessage());
        }
    }
}
