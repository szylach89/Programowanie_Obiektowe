package zad4;

public class PasswordValidator implements Validatable{

    private class ValidationResult {
        boolean valid;
        String message;

        public ValidationResult(boolean valid, String message) {
            this.valid = valid;
            this.message = message;
        }
    }

    @Override
    public void validate() {
        ValidationResult v = new ValidationResult(true, "Hasło poprawne");
        System.out.println("Wynik: " + v.valid + ", " + v.message);
    }
}
