package zad7;

public class Main {
    static void main() {
        Validator v = new Validator() {
            @Override
            public boolean isValid(String value) {
                if (value != null && value.contains("@") && value.substring(value.indexOf("@")).contains(".")) {
                    return true;
                }
                else {
                    return false;
                }
            }
        };

        System.out.println(v.isValid("a@g.p"));
        System.out.println(v.isValid("a@.p"));
        System.out.println(v.isValid("a@pl"));
        System.out.println(v.isValid("a.pl"));
    }
}
