package zad4;

public class Main {
    static void main() {
        String[] mails = {"Jan.Kowalski@proton.me", "asdf"};

        for (String s : mails) {
            try {
                validateEmail(s);
                System.out.println("Mail jest git");
            }
            catch (InvalidEmailException e) {
                System.out.println("Mail nieprawidłowy");
            }
        }
    }

    public static void validateEmail(
            String email
    ) throws InvalidEmailException {

        if (email == null
                || !email.contains("@")
                || !(email.substring(email.indexOf("@"))).contains(".")) {

            throw new InvalidEmailException(
                    "Niepoprawny adres e-mail."
            );
        }
    }
}
