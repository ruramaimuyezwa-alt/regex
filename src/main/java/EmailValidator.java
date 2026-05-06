import java.util.regex.*;

public class EmailValidator {

    private static final String REGEX =
            "^[A-Za-z0-9+_.]+@[A-Za-z0-9]+(\\.[A-Za-z0-9]+)*\\.[A-Za-z]{2,}$";

    public static boolean isValidEmail(String email) {
        return Pattern.compile(REGEX).matcher(email).matches();
    }
}