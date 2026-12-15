package jeuderole.player.domain;

import java.util.Locale;
import java.util.regex.Pattern;
import jeuderole.player.domain.exception.InvalidEmailException;

public record Email(String value) {

    private static final Pattern FORMAT = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public Email {
        if (!isValid(value)) {
            throw new InvalidEmailException();
        }
    }

    public static boolean isValid(String value) {
        return value != null && FORMAT.matcher(value).matches();
    }

    public String normalized() {
        return value.toLowerCase(Locale.ROOT);
    }
}
